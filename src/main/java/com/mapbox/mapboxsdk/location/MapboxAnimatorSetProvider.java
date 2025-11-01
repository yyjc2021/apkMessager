package com.mapbox.mapboxsdk.location;

import android.animation.AnimatorSet;
import android.view.animation.Interpolator;
import java.util.List;
import p000X.C0ID;

/* loaded from: classes10.dex */
public class MapboxAnimatorSetProvider {
    public static MapboxAnimatorSetProvider instance;

    public static MapboxAnimatorSetProvider getInstance() {
        MapboxAnimatorSetProvider mapboxAnimatorSetProvider = instance;
        if (mapboxAnimatorSetProvider != null) {
            return mapboxAnimatorSetProvider;
        }
        MapboxAnimatorSetProvider mapboxAnimatorSetProvider2 = new MapboxAnimatorSetProvider();
        instance = mapboxAnimatorSetProvider2;
        return mapboxAnimatorSetProvider2;
    }

    public void startAnimation(List list, Interpolator interpolator, long j) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(list);
        animatorSet.setInterpolator(interpolator);
        animatorSet.setDuration(j);
        C0ID.A00(animatorSet);
    }
}
