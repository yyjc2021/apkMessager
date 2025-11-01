package com.facebook.tigon.video;

import android.content.Context;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import p000X.AbstractC152207Ac;
import p000X.C0M4;
import p000X.C271818c;
import p000X.C271918d;

/* loaded from: classes4.dex */
public final class MainTigonDataSourceFactory extends AbstractC152207Ac {
    public static MainTigonDataSourceFactory A08;
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public ScheduledExecutorService A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final Context A07;

    static {
        MainTigonDataSourceFactory.class.toString();
    }

    public MainTigonDataSourceFactory(Context context) {
        this.A06 = new C271818c(65859);
        this.A05 = new C271818c(16904);
        this.A07 = context;
        this.A04 = Executors.newScheduledThreadPool(1);
        this.A01 = new C271818c(65860);
        this.A03 = new C271818c(98394);
        this.A02 = new C271918d(16918);
        this.A00 = new C271818c(16919);
    }

    public static synchronized MainTigonDataSourceFactory A00(Context context) {
        try {
            if (A08 == null) {
                try {
                    A08 = new MainTigonDataSourceFactory(context);
                } catch (Exception e) {
                    e.getMessage();
                }
            }
        } finally {
        }
        return A08;
    }

    public MainTigonDataSourceFactory() {
    }
}
