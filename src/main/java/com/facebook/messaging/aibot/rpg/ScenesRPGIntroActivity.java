package com.facebook.messaging.aibot.rpg;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.base.activity.FbFragmentActivity;
import java.util.Map;
import p000X.AbstractC069208n;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22364AkP;
import p000X.AnonymousClass001;
import p000X.B4A;
import p000X.C08O;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0X0;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.EnumC25904CJc;

/* loaded from: classes6.dex */
public final class ScenesRPGIntroActivity extends FbFragmentActivity {
    public final int A01 = View.generateViewId();
    public final C273418w A00 = AbstractC22354AkF.A0U(this);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        EnumC25904CJc enumC25904CJcValueOf;
        super.A31(bundle);
        Bundle bundleA0B = AbstractC22356AkH.A0B(this);
        if (bundleA0B == null) {
            throw AnonymousClass001.A0P("ScenesRPGIntroActivity should be started with arguments");
        }
        long j = bundleA0B.getLong("ScenesRPGIntroActivity.activity_id");
        String string = bundleA0B.getString("ScenesRPGIntroActivity.info_type");
        if (string == null || (enumC25904CJcValueOf = EnumC25904CJc.valueOf(string)) == null) {
            enumC25904CJcValueOf = EnumC25904CJc.A02;
        }
        long j2 = bundleA0B.getLong("ScenesRPGIntroActivity.thread_fb_id");
        if (C18O.A0G() != null) {
            C0X0 c0x0BH4 = BH4();
            int i = this.A01;
            Long lValueOf = Long.valueOf(j2);
            C24750yX.A0G(c0x0BH4, 0);
            B4A b4a = new B4A();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putLong("activity_id", j);
            bundleA0G.putString("info_type", enumC25904CJcValueOf.name());
            if (lValueOf != null) {
                bundleA0G.putLong("thread_id", j2);
            }
            b4a.setArguments(bundleA0G);
            C0A7 c0a7 = new C0A7(c0x0BH4);
            Class<?> cls = b4a.getClass();
            Map map = C08O.A03;
            C24750yX.A0G(cls, 1);
            c0a7.A0T(b4a, AbstractC069208n.A01(cls), i);
            c0a7.A0G = true;
            c0a7.A07();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int iA00 = C0DX.A00(-482630675);
        super.onCreate(bundle);
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(this);
        frameLayoutA08.setId(this.A01);
        AbstractC22356AkH.A15(frameLayoutA08, -1);
        AbstractC22364AkP.A0q(frameLayoutA08, this.A00.A00);
        setContentView(frameLayoutA08);
        C0DX.A07(1776565181, iA00);
    }
}
