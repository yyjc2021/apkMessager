package com.facebook.accessibility.logging;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import p000X.C0M4;
import p000X.C271918d;
import p000X.C27801Bb;
import p000X.C45U;
import p000X.InterfaceC76673fl;

/* loaded from: classes4.dex */
public final class TouchExplorationStateChangeDetector {
    public AccessibilityManager.TouchExplorationStateChangeListener A00;
    public InterfaceC76673fl A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04 = new C271918d((InterfaceC76673fl) null, 32769);

    public TouchExplorationStateChangeDetector(C45U c45u) {
        C271918d c271918d = new C271918d((InterfaceC76673fl) null, 66026);
        this.A03 = c271918d;
        this.A02 = new C27801Bb((Context) c271918d.get(), 131268);
        this.A01 = c45u.BBz();
        this.A00 = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: X.4yA
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public void onTouchExplorationStateChanged(boolean z) {
                this.A00.A04.get();
            }
        };
    }
}
