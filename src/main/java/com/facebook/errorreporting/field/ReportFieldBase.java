package com.facebook.errorreporting.field;

import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AnonymousClass001;
import p000X.C19570oI;
import p000X.C24750yX;

/* loaded from: classes.dex */
public class ReportFieldBase {
    public static int autoId = 1;

    /* renamed from: id */
    public int f3523id;
    public final String name;
    public final boolean requiresConsent;
    public static final C19570oI Companion = new C19570oI();
    public static final Set sNoConsentNeeded = AnonymousClass001.A0x();

    public ReportFieldBase(int i, String str, boolean z) {
        C24750yX.A0G(str, 2);
        this.f3523id = i;
        this.name = str;
        this.requiresConsent = z;
        int i2 = autoId;
        if (i == 0) {
            autoId = i2 + 1;
            this.f3523id = i2;
        } else {
            autoId = Math.max(i2, i + 1);
        }
        if (z) {
            return;
        }
        sNoConsentNeeded.add(str);
    }

    public static final String getUnmarkedKey(String str) {
        C24750yX.A0G(str, 0);
        return str;
    }

    public static final boolean requiresConsent(String str) {
        C24750yX.A0G(str, 0);
        return !sNoConsentNeeded.contains(str);
    }

    public final int getId() {
        return this.f3523id;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getRequiresConsent() {
        return this.requiresConsent;
    }

    public final boolean isRequiresConsent() {
        return this.requiresConsent;
    }

    public final void setId(int i) {
        this.f3523id = i;
    }

    public /* synthetic */ ReportFieldBase(int i, String str, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i2 & 4) != 0 ? true : z);
    }
}
