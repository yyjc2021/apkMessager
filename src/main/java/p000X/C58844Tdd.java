package p000X;

import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.blocking.MontageHiddenUsersActivity;
import com.facebook.messaging.montage.plugins.core.privacysettings.mutedstories.PrivacySettingsMutedStories;
import com.facebook.messaging.montage.plugins.core.privacysettings.storyaudience.PrivacySettingsMontageAudience;
import com.facebook.messaging.montage.prefs.MontageAudiencePreferenceActivity;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tdd, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58844Tdd implements EAS {
    public int A00;
    public Context A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C4H2 A04;
    public C1YE A05;
    public InterfaceC36308HNj A06;
    public PrivacySettingsMutedStories A07;
    public PrivacySettingsMontageAudience A08;
    public Object A09;
    public Object A0A;

    /* JADX WARN: Removed duplicated region for block: B:22:0x005f A[Catch: Exception -> 0x0064, all -> 0x006a, TryCatch #1 {Exception -> 0x0064, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:17:0x003a, B:19:0x0044, B:21:0x005a, B:23:0x0061, B:22:0x005f, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:35:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A09 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            String strA00 = AbstractC165597oP.A00(87);
            c1ye.A02("messaging.montage.core.privacysettings.mutedstories.PrivacySettingsMutedStories");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178078Yv.A00 != i || (bool = AbstractC178078Yv.A01) == null) ? AbstractC178078Yv.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A03;
                        if (!AbstractC93764aE.A1G()) {
                            C24750yX.A0G(fbUserSession, 1);
                            PrivacySettingsMutedStories privacySettingsMutedStories = new PrivacySettingsMutedStories();
                            privacySettingsMutedStories.A00 = fbUserSession;
                            privacySettingsMutedStories.A01 = C273318u.A00(99787);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A07 = privacySettingsMutedStories;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A09 = obj;
                    }
                } catch (Exception e) {
                    this.A09 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A09 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005f A[Catch: Exception -> 0x0064, all -> 0x006a, TryCatch #1 {Exception -> 0x0064, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:17:0x003a, B:19:0x0044, B:21:0x005a, B:23:0x0061, B:22:0x005f, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:35:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0A == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            String strA00 = AbstractC165597oP.A00(87);
            c1ye.A02("messaging.montage.core.privacysettings.storyaudience.PrivacySettingsMontageAudience");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178078Yv.A00 != i || (bool = AbstractC178078Yv.A01) == null) ? AbstractC178078Yv.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A03;
                        if (!AbstractC93764aE.A1G()) {
                            C24750yX.A0G(fbUserSession, 1);
                            PrivacySettingsMontageAudience privacySettingsMontageAudience = new PrivacySettingsMontageAudience();
                            privacySettingsMontageAudience.A00 = fbUserSession;
                            privacySettingsMontageAudience.A01 = C273318u.A00(99787);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A08 = privacySettingsMontageAudience;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0A = obj;
                    }
                } catch (Exception e) {
                    this.A0A = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0A != C1Y5.A03;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
    @Override // p000X.EAS
    public List ALS(C0Kf c0Kf) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A05;
        String strA0h = AbstractC56224RyX.A0h(c1ye);
        try {
            int i = this.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(A01() ? 1 : 0);
                int i3 = A1N;
                if (A00()) {
                    i3 = A1N + 1;
                }
                this.A00 = i3;
                i2 = i3;
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
            try {
                if (A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.montage.core.privacysettings.storyaudience.PrivacySettingsMontageAudience", strA0h);
                    try {
                        PrivacySettingsMontageAudience privacySettingsMontageAudience = this.A08;
                        Context context = this.A01;
                        C24750yX.A0G(context, 0);
                        C34350GJk c34350GJk = (C34350GJk) C273418w.A0D(privacySettingsMontageAudience.A01);
                        String string = context.getResources().getString(2132030896);
                        C24750yX.A0C(string);
                        ECI.A1E(c0Kf, c34350GJk.A01(new Intent(context, (Class<?>) MontageAudiencePreferenceActivity.class), TRw.A00(context), null, string, null, "story_audience"), arrayListA0u);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A00()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.montage.core.privacysettings.mutedstories.PrivacySettingsMutedStories", strA0h);
                    PrivacySettingsMutedStories privacySettingsMutedStories = this.A07;
                    Context context2 = this.A01;
                    C24750yX.A0G(context2, 0);
                    C34350GJk c34350GJk2 = (C34350GJk) C273418w.A0D(privacySettingsMutedStories.A01);
                    String string2 = context2.getResources().getString(2132033595);
                    C24750yX.A0C(string2);
                    ECI.A1E(c0Kf, c34350GJk2.A01(new Intent(context2, (Class<?>) MontageHiddenUsersActivity.class), TRw.A00(context2), null, string2, null, "muted_stories"), arrayListA0u);
                    C18P.A18(c1ye);
                }
                return arrayListA0u;
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.EAS
    public void Bh9() {
        C18N.A19();
        AbstractC56225RyY.A1E(this.A05);
    }

    @Override // p000X.EAS
    public void DDt() {
        C18N.A19();
        AbstractC56224RyX.A0v(this.A05);
    }

    @Override // p000X.EAS
    public void DHE() {
        C18N.A19();
        AbstractC56224RyX.A0w(this.A05);
    }
}
