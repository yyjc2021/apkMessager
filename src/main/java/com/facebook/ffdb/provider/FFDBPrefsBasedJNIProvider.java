package com.facebook.ffdb.provider;

import android.content.Context;
import com.facebook.falco.fabric.FFSingletonJNILogger;
import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import p000X.AbstractC56223RyW;
import p000X.C18N;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28051Cd;
import p000X.C48c;
import p000X.C4JX;

/* loaded from: classes2.dex */
public final class FFDBPrefsBasedJNIProvider implements C4JX {
    public String A00;
    public boolean A01;
    public final C273418w A02;
    public final Context A03;
    public final C28051Cd A04;

    public FFDBPrefsBasedJNIProvider(Context context) {
        C24750yX.A0G(context, 1);
        C28051Cd c28051Cd = new C28051Cd("ffdb_token");
        this.A04 = c28051Cd;
        this.A03 = context;
        C273418w c273418wA00 = C273518x.A00(65663);
        this.A02 = c273418wA00;
        this.A00 = "";
        String strBGH = ((FbSharedPreferences) c273418wA00.A00.get()).BGH(c28051Cd);
        String str = strBGH != null ? strBGH : "";
        this.A00 = str;
        if (str.length() > 0) {
            A00();
            FFSingletonJNILogger.setFFDBToken(this.A00);
        }
    }

    @NeverInline
    private final void A00() {
        if (this.A01) {
            return;
        }
        try {
            C20050pB.A06(this.A03.getApplicationContext(), null, 0);
            this.A01 = true;
        } catch (IOException e) {
            throw C18N.A0r(AbstractC56223RyW.A00(28), e);
        }
    }

    @Override // p000X.C4JX
    public String Ani() {
        if (!this.A01) {
            return this.A00;
        }
        String fFDBToken = FFSingletonJNILogger.getFFDBToken();
        String str = this.A00;
        if (str.length() > 0 && !str.equals(fFDBToken)) {
            this.A00 = fFDBToken;
            C48c c48cA0A = C273418w.A0A(this.A02);
            c48cA0A.CkF(this.A04, fFDBToken);
            c48cA0A.commit();
        }
        C24750yX.A0F(fFDBToken);
        return fFDBToken;
    }

    @Override // p000X.C4JX
    public boolean BDw() {
        if (this.A01) {
            return FFSingletonJNILogger.shouldRequestDebugConfig();
        }
        return false;
    }

    @Override // p000X.C4JX
    public void CyJ(String str) {
        if (this.A01) {
            FFSingletonJNILogger.setDebugUserId(str);
        }
    }

    @Override // p000X.C4JX
    public void Cyx(String str) {
        C24750yX.A0G(str, 0);
        this.A00 = str;
        C48c c48cA0A = C273418w.A0A(this.A02);
        c48cA0A.CkF(this.A04, str);
        c48cA0A.commit();
        A00();
        FFSingletonJNILogger.setFFDBToken(str);
    }

    @Override // p000X.C4JX
    public void D4f() {
        if (this.A01) {
            FFSingletonJNILogger.setShouldRequestDebugConfig(false);
        }
    }
}
