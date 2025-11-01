package com.facebook.wearable.mediastream.model;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC52479Po3;
import p000X.AnonymousClass001;
import p000X.BTG;
import p000X.P7G;
import p000X.Q99;

/* loaded from: classes10.dex */
public abstract class SUPToggleState {
    public static final Q99 Companion = new Q99();
    public static Boolean deviceIsReadyToConnect = null;
    public static boolean hingeOpen = true;
    public static boolean viewVisible = true;

    public /* synthetic */ SUPToggleState(DefaultConstructorMarker defaultConstructorMarker) {
    }

    public static /* synthetic */ SUPToggleState getUpdatedStatusIndicatorAttributes$default(SUPToggleState sUPToggleState, Boolean bool, AbstractC52479Po3 abstractC52479Po3, Boolean bool2, Boolean bool3, Boolean bool4, int i, Object obj) {
        if (obj != null) {
            throw AnonymousClass001.A0q("Super calls with default arguments not supported in this target, function: getUpdatedStatusIndicatorAttributes");
        }
        if ((i & 1) != 0) {
            bool = null;
        }
        if ((i & 2) != 0) {
            abstractC52479Po3 = null;
        }
        if ((i & 4) != 0) {
            bool2 = null;
        }
        if ((i & 8) != 0) {
            bool3 = null;
        }
        if ((i & 16) != 0) {
            bool4 = null;
        }
        return sUPToggleState.getUpdatedStatusIndicatorAttributes(bool, abstractC52479Po3, bool2, bool3, bool4);
    }

    public AbstractC52479Po3 getCurrentStatusIndicatorState() {
        return null;
    }

    public SUPToggleState getUpdatedStatusIndicatorAttributes(Boolean bool, AbstractC52479Po3 abstractC52479Po3, Boolean bool2, Boolean bool3, Boolean bool4) {
        return null;
    }

    public SUPToggleState toConnected(boolean z) {
        return new P7G(new BTG(null, 31, false), z);
    }

    public SUPToggleState() {
    }
}
