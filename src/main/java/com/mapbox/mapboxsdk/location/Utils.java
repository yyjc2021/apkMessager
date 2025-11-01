package com.mapbox.mapboxsdk.location;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.location.Location;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.maps.Projection;
import p000X.AbstractC11090Sv;
import p000X.AbstractC36435HSq;

/* loaded from: classes10.dex */
public final class Utils {
    public static final String TAG = "Mbgl-com.mapbox.mapboxsdk.location.Utils";

    public static float calculateZoomLevelRadius(MapboxMap mapboxMap, Location location) {
        if (location == null) {
            return 0.0f;
        }
        return (float) (location.getAccuracy() * (1.0d / mapboxMap.projection.nativeMapView.getMetersPerPixelAtLatitude(location.getLatitude())));
    }

    public static void ensureShadowGradientRadius(Drawable drawable) {
        if (drawable instanceof GradientDrawable) {
            ((GradientDrawable) drawable).setGradientRadius(1.0f);
            return;
        }
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            for (int i = 0; i < layerDrawable.getNumberOfLayers(); i++) {
                Drawable drawable2 = layerDrawable.getDrawable(i);
                if (drawable2 instanceof GradientDrawable) {
                    ((GradientDrawable) drawable2).setGradientRadius(1.0f);
                }
            }
        }
    }

    public static Bitmap generateShadow(Drawable drawable, float f) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
        Canvas canvasA0S = AbstractC36435HSq.A0S(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvasA0S.getWidth(), canvasA0S.getHeight());
        try {
            drawable.draw(canvasA0S);
            int even = toEven(intrinsicWidth + f);
            int even2 = toEven(intrinsicHeight + f);
            AbstractC11090Sv.A00(bitmapCreateBitmap);
            return Bitmap.createScaledBitmap(bitmapCreateBitmap, even, even2, false);
        } catch (IllegalArgumentException e) {
            e.getMessage();
            throw e;
        }
    }

    public static boolean immediateAnimation(Projection projection, LatLng latLng, LatLng latLng2) {
        return latLng.distanceTo(latLng2) / projection.nativeMapView.getMetersPerPixelAtLatitude((latLng.latitude + latLng2.latitude) / 2.0d) > 50000.0d;
    }

    public static float normalize(float f) {
        return ((f % 360.0f) + 360.0f) % 360.0f;
    }

    public static float shortestRotation(float f, float f2) {
        double d = f2 - f;
        return d > 180.0d ? f + 360.0f : d < -180.0d ? f - 360.0f : f;
    }

    public static int toEven(float f) {
        int i = (int) (f + 0.5f);
        return i % 2 == 1 ? i - 1 : i;
    }
}
