package org.example.domain;

import static java.util.Objects.isNull;

public enum Features {
    TRAILERS("Trailers"),
    COMMENTARIES("Commentaries"),
    DELETED_SCENES("Deleted Scenes"),
    BEHIND_THE_SCENES("Behind the Scenes");

    private final String value;

    Features(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static Features fromValue(String value) {
        if(isNull(value)||value.isEmpty()) {
            return null;
        }

        Features[] features = Features.values();
        for (Features feature : features) {
            if (feature.getValue().equals(value)) {
                return feature;
            }
        }
        return null;
    }
    //set('Trailers', 'Commentaries', 'Deleted Scenes', 'Behind the Scenes')
}
