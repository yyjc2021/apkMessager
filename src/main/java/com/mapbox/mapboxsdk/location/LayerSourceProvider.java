package com.mapbox.mapboxsdk.location;

import com.mapbox.geojson.Feature;
import com.mapbox.mapboxsdk.style.expressions.Expression;
import com.mapbox.mapboxsdk.style.layers.CircleLayer;
import com.mapbox.mapboxsdk.style.layers.Layer;
import com.mapbox.mapboxsdk.style.layers.LayoutPropertyValue;
import com.mapbox.mapboxsdk.style.layers.SymbolLayer;
import com.mapbox.mapboxsdk.style.sources.GeoJsonOptions;
import com.mapbox.mapboxsdk.style.sources.GeoJsonSource;
import com.mapbox.mapboxsdk.style.sources.Source;
import p000X.AbstractC22355AkG;
import p000X.AbstractC50865Og0;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class LayerSourceProvider {
    public static final String EMPTY_STRING = "";
    public static final int MAPBOX_MAP_MAX_ZOOM_LEVEL = 22;

    public Layer generateAccuracyLayer() {
        CircleLayer circleLayer = new CircleLayer(LocationComponentConstants.ACCURACY_LAYER, LocationComponentConstants.LOCATION_SOURCE);
        circleLayer.setProperties(AbstractC50865Og0.A0c(Expression.interpolate(Expression.exponential(AbstractC50865Og0.A0Z(Float.valueOf(2.0f))), Expression.zoom(), Expression.Stop.toExpressionArray(new Expression.Stop(AbstractC93734aB.A10(), AbstractC22355AkG.A0o()), new Expression.Stop(22, Expression.get(AbstractC50865Og0.A0Z(LocationComponentConstants.PROPERTY_ACCURACY_RADIUS))))), "circle-radius"), AbstractC50865Og0.A0c(Expression.get(AbstractC50865Og0.A0Z(LocationComponentConstants.PROPERTY_ACCURACY_COLOR)), "circle-color"), AbstractC50865Og0.A0c(Expression.get(AbstractC50865Og0.A0Z(LocationComponentConstants.PROPERTY_ACCURACY_ALPHA)), "circle-opacity"), AbstractC50865Og0.A0c(Expression.get(AbstractC50865Og0.A0Z(LocationComponentConstants.PROPERTY_ACCURACY_COLOR)), "circle-stroke-color"), AbstractC50865Og0.A0c("map", "circle-pitch-alignment"));
        return circleLayer;
    }

    public Layer generateLayer(String str) {
        SymbolLayer symbolLayer = new SymbolLayer(str, LocationComponentConstants.LOCATION_SOURCE);
        Boolean boolA0K = AnonymousClass001.A0K();
        LayoutPropertyValue layoutPropertyValueA0b = AbstractC50865Og0.A0b(boolA0K, "icon-allow-overlap");
        LayoutPropertyValue layoutPropertyValueA0b2 = AbstractC50865Og0.A0b(boolA0K, "icon-ignore-placement");
        LayoutPropertyValue layoutPropertyValueA0b3 = AbstractC50865Og0.A0b("map", "icon-rotation-alignment");
        Expression.ExpressionLiteral expressionLiteralA0Z = AbstractC50865Og0.A0Z(str);
        Float fA0o = AbstractC22355AkG.A0o();
        symbolLayer.setProperties(layoutPropertyValueA0b, layoutPropertyValueA0b2, layoutPropertyValueA0b3, AbstractC50865Og0.A0b(Expression.match(expressionLiteralA0Z, AbstractC50865Og0.A0Z(fA0o), new Expression.Stop(LocationComponentConstants.FOREGROUND_LAYER, Expression.get(AbstractC50865Og0.A0Z(LocationComponentConstants.PROPERTY_GPS_BEARING))), new Expression.Stop(LocationComponentConstants.BACKGROUND_LAYER, Expression.get(AbstractC50865Og0.A0Z(LocationComponentConstants.PROPERTY_GPS_BEARING))), new Expression.Stop(LocationComponentConstants.SHADOW_LAYER, Expression.get(AbstractC50865Og0.A0Z(LocationComponentConstants.PROPERTY_GPS_BEARING))), new Expression.Stop(LocationComponentConstants.BEARING_LAYER, Expression.get(AbstractC50865Og0.A0Z(LocationComponentConstants.PROPERTY_COMPASS_BEARING)))), "icon-rotate"), AbstractC50865Og0.A0b(Expression.match(AbstractC50865Og0.A0Z(str), AbstractC50865Og0.A0Z(""), new Expression.Stop(LocationComponentConstants.FOREGROUND_LAYER, AbstractC50865Og0.A0a("case", new Expression[]{Expression.get(AbstractC50865Og0.A0Z(LocationComponentConstants.PROPERTY_LOCATION_STALE)), Expression.get(AbstractC50865Og0.A0Z(LocationComponentConstants.PROPERTY_FOREGROUND_STALE_ICON)), Expression.get(AbstractC50865Og0.A0Z(LocationComponentConstants.PROPERTY_FOREGROUND_ICON))})), new Expression.Stop(LocationComponentConstants.BACKGROUND_LAYER, AbstractC50865Og0.A0a("case", new Expression[]{Expression.get(AbstractC50865Og0.A0Z(LocationComponentConstants.PROPERTY_LOCATION_STALE)), Expression.get(AbstractC50865Og0.A0Z(LocationComponentConstants.PROPERTY_BACKGROUND_STALE_ICON)), Expression.get(AbstractC50865Og0.A0Z(LocationComponentConstants.PROPERTY_BACKGROUND_ICON))})), new Expression.Stop(LocationComponentConstants.SHADOW_LAYER, AbstractC50865Og0.A0Z(LocationComponentConstants.SHADOW_ICON)), new Expression.Stop(LocationComponentConstants.BEARING_LAYER, Expression.get(AbstractC50865Og0.A0Z(LocationComponentConstants.PROPERTY_BEARING_ICON)))), "icon-image"), AbstractC50865Og0.A0b(Expression.match(AbstractC50865Og0.A0Z(str), Expression.literal((Object[]) new Float[]{fA0o, fA0o}), new Expression.Stop(AbstractC50865Og0.A0Z(LocationComponentConstants.FOREGROUND_LAYER), Expression.get(AbstractC50865Og0.A0Z(LocationComponentConstants.PROPERTY_FOREGROUND_ICON_OFFSET))), new Expression.Stop(AbstractC50865Og0.A0Z(LocationComponentConstants.SHADOW_LAYER), Expression.get(AbstractC50865Og0.A0Z(LocationComponentConstants.PROPERTY_SHADOW_ICON_OFFSET)))), "icon-offset"));
        return symbolLayer;
    }

    public GeoJsonSource generateSource(Feature feature) {
        String str = Source.TAG;
        GeoJsonOptions geoJsonOptions = new GeoJsonOptions();
        geoJsonOptions.withMaxZoom(16);
        return new GeoJsonSource(LocationComponentConstants.LOCATION_SOURCE, feature, geoJsonOptions);
    }
}
