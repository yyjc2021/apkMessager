package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.preference.Preference;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.messaging.messengerprefs.RingtoneInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.audience.picker.MontageAudiencePickerActivity;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySetting;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Grv, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35431Grv implements E89 {

    /* renamed from: $t */
    public final int f1912$t;
    public final Object A00;

    public C35431Grv(Object obj, int i) {
        this.f1912$t = i;
        this.A00 = obj;
    }

    public static void A00(C27808D5i c27808D5i, Object obj, int i) {
        c27808D5i.A00 = new C35431Grv(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.E89
    public final void CIg(View view, Object obj) {
        String str;
        F4T f4t;
        switch (this.f1912$t) {
            case 0:
                C24750yX.A0G(obj, 1);
                C33708FuF c33708FuF = (C33708FuF) this.A00;
                String strA0v = AbstractC22356AkH.A0v(obj);
                FbUserSession fbUserSession = c33708FuF.A00.A00;
                if (fbUserSession != null) {
                    C33171bQ c33171bQ = (C33171bQ) C1C7.A05(fbUserSession, 67554);
                    if (strA0v.equals(AbstractC33191bS.A00(C33171bQ.A00(c33171bQ, true)))) {
                        return;
                    }
                    for (Integer num : AbstractC33191bS.A00) {
                        if (C24750yX.areEqual(AbstractC33191bS.A00(num), strA0v)) {
                            c33171bQ.A01(num);
                            return;
                        }
                    }
                    return;
                }
                C18N.A1A();
                throw C0RU.createAndThrow();
            case 1:
                C24750yX.A0G(obj, 1);
                ((C31942Ew8) this.A00).A05.invoke(obj);
                return;
            case 2:
                C24750yX.A0G(obj, 1);
                Preference preference = (Preference) this.A00;
                Preference.OnPreferenceChangeListener onPreferenceChangeListener = preference.getOnPreferenceChangeListener();
                if (onPreferenceChangeListener != null) {
                    onPreferenceChangeListener.onPreferenceChange(preference, obj);
                    return;
                }
                return;
            case 3:
                F4T f4t2 = ((C33808Fw4) this.A00).A00;
                C34423GQp c34423GQp = f4t2.A02;
                C24750yX.A0F(c34423GQp);
                FbUserSession fbUserSession2 = f4t2.A01;
                if (fbUserSession2 == null) {
                    throw AnonymousClass001.A0O();
                }
                if (c34423GQp.A06()) {
                    String strA03 = c34423GQp.A03(fbUserSession2);
                    c34423GQp.A07.AFq(C18N.A0y(ImmutableList.m411of((Object) c34423GQp.A08)));
                    String strA032 = c34423GQp.A03(fbUserSession2);
                    RingtoneInfo ringtoneInfoA01 = c34423GQp.A01();
                    GFL.A00(c34423GQp.A05, strA03, strA032, ringtoneInfoA01 != null ? ringtoneInfoA01.A00 : null, c34423GQp.A02);
                }
                C1288265b c1288265b = f4t2.A03;
                if (c1288265b != null) {
                    c1288265b.A06();
                    f4t2.A03 = null;
                }
                C34423GQp c34423GQp2 = f4t2.A02;
                C24750yX.A0F(c34423GQp2);
                String strA02 = c34423GQp2.A02();
                C06D.A02(strA02);
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(strA02);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                C06D.A02(uriA04);
                C24750yX.A0C(uriA04);
                F4T.A02(uriA04, f4t2);
                f4t2.A00 = uriA04;
                f4t2.A1d();
                return;
            case 4:
                F4T f4t3 = ((C33808Fw4) this.A00).A00;
                f4t3.A00 = Uri.EMPTY;
                C34423GQp c34423GQp3 = f4t3.A02;
                C24750yX.A0F(c34423GQp3);
                FbUserSession fbUserSession3 = f4t3.A01;
                if (fbUserSession3 == null) {
                    throw AnonymousClass001.A0O();
                }
                c34423GQp3.A05(fbUserSession3, "");
                f4t = f4t3;
                f4t.A1d();
                return;
            case 5:
                C24750yX.A0G(obj, 1);
                C33808Fw4 c33808Fw4 = (C33808Fw4) this.A00;
                String strA0v2 = AbstractC22356AkH.A0v(obj);
                F4T f4t4 = c33808Fw4.A00;
                Uri uriA042 = null;
                try {
                    uriA042 = C0C4.A04(strA0v2);
                } catch (SecurityException | UnsupportedOperationException unused2) {
                }
                C06D.A02(uriA042);
                C24750yX.A0C(uriA042);
                f4t4.A00 = uriA042;
                C34423GQp c34423GQp4 = f4t4.A02;
                C24750yX.A0F(c34423GQp4);
                FbUserSession fbUserSession4 = f4t4.A01;
                if (fbUserSession4 == null) {
                    throw AnonymousClass001.A0O();
                }
                c34423GQp4.A05(fbUserSession4, strA0v2);
                F4T.A02(uriA042, f4t4);
                f4t = f4t4;
                f4t.A1d();
                return;
            case 6:
                C24750yX.A0G(obj, 1);
                G2N g2n = (G2N) this.A00;
                String strA0v3 = AbstractC22356AkH.A0v(obj);
                F4I f4i = g2n.A02;
                if (!strA0v3.equals(f4i.A04) || "CUSTOM".equals(strA0v3)) {
                    C32996Fgv c32996FgvA01 = F4I.A01(f4i);
                    if (c32996FgvA01 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (f4i.A02 != null) {
                        FZH fzh = (FZH) C273418w.A0D(c32996FgvA01.A04);
                        if (!((C34581eE) C273418w.A0D(fzh.A03)).A00() || !FbNetworkManager.A07(fzh.A02.A00)) {
                            AbstractC165617oR.A1T(ECH.A0e(c32996FgvA01.A09), 2132029019);
                            return;
                        }
                        f4i.A04 = strA0v3;
                        f4i.A1f();
                        f4i.A1d();
                        if (C24750yX.areEqual(f4i.A04, "CUSTOM")) {
                            Context context = f4i.getContext();
                            if (context == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            FKO fko = FKO.A02;
                            Intent intentA0E = C18N.A0E(context, MontageAudiencePickerActivity.class);
                            intentA0E.putExtra("mode", fko);
                            Context context2 = f4i.getContext();
                            if (context2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            AbstractC10200Or.A09(context2, intentA0E);
                            return;
                        }
                        return;
                    }
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                return;
            case 7:
                C24750yX.A0G(obj, 1);
                C34015G0g c34015G0g = ((C31892EvJ) this.A00).A00;
                Integer num2 = (Integer) obj;
                int iIntValue = num2.intValue();
                F4R f4r = c34015G0g.A01;
                Integer num3 = f4r.A03;
                Integer numValueOf = num3 != null ? Integer.valueOf(C2MS.A00(num3)) : null;
                Integer num4 = C0RG.A00;
                long j = (numValueOf == null || numValueOf.intValue() != C2MS.A00(num4)) ? (numValueOf == null || numValueOf.intValue() != C2MS.A00(C0RG.A01)) ? 0L : 2L : 1L;
                long j2 = iIntValue == C2MS.A00(num4) ? 1L : iIntValue == C2MS.A00(C0RG.A01) ? 2L : 0L;
                long j3 = iIntValue == C2MS.A00(num4) ? 12L : iIntValue == C2MS.A00(C0RG.A01) ? 13L : 0L;
                PrivacyContext privacyContextNewPrivacyContextWithTransportKeyNative = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative(null, "AdvancedCrypto");
                C24750yX.A0C(privacyContextNewPrivacyContextWithTransportKeyNative);
                GH9.A00(privacyContextNewPrivacyContextWithTransportKeyNative, j3, j2, j, 7L);
                Integer num5 = f4r.A03;
                if (num5 == null || C2MS.A00(num5) != iIntValue) {
                    C5QX c5qx = f4r.A00;
                    if (c5qx == null) {
                        str = "msysAdvancedCryptoMutationService";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    ThreadKey threadKey = c34015G0g.A00;
                    Integer numA00 = C2MR.A00(num2);
                    EEI eei = new EEI(iIntValue, 2, threadKey, f4r);
                    boolean zA1X = AbstractC165627oS.A1X(1, threadKey, numA00);
                    boolean zA0V = ThreadKey.A0V(threadKey);
                    if (!zA0V) {
                        throw C18N.A0k();
                    }
                    C30276EGe c30276EGeA02 = C5QX.A02(c5qx);
                    C18N.A1T(zA0V);
                    MailboxFeature mailboxFeature = (MailboxFeature) c30276EGeA02.A05.get();
                    long j4 = threadKey.A01;
                    int iA00 = C2MS.A00(numA00);
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, zA1X ? 1 : 0);
                    C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
                    int iA02 = AbstractC62092re.A02(c1070751eA07, "runTamClientThreadUpdateGroupMemberAddMode");
                    C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, new C59031Th3(iA02, iA00, 2, j4, c1070751eA07, mailboxFeature), zA1X), iA02);
                    c1070751eA07.addResultCallback(eei);
                    return;
                }
                return;
            case 8:
                C24750yX.A0G(obj, 1);
                G0p g0p = (G0p) this.A00;
                String strA0v4 = AbstractC22356AkH.A0v(obj);
                F48 f48 = g0p.A00;
                C34430GRj c34430GRj = f48.A01;
                if (c34430GRj == null) {
                    str = "controller";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                C28051Cd c28051Cd = g0p.A01;
                C24750yX.A0G(c28051Cd, 1);
                C48c c48cA0A = C273418w.A0A(c34430GRj.A0B);
                c48cA0A.CkF(c28051Cd, strA0v4);
                c48cA0A.commit();
                C34430GRj.A00(c34430GRj, c28051Cd).setSummary(strA0v4);
                C34430GRj.A02(c34430GRj, strA0v4, C34430GRj.A00(c34430GRj, c28051Cd).getTitle().toString());
                f4t = f48;
                f4t.A1d();
                return;
            default:
                C24750yX.A0G(obj, 1);
                F4F f4f = ((C34106G5n) this.A00).A09;
                String str2 = (String) obj;
                C24750yX.A0G(str2, 0);
                C34106G5n c34106G5n = f4f.A04;
                if (c34106G5n == null) {
                    str = "presenter";
                } else {
                    ReachabilitySetting reachabilitySetting = f4f.A05;
                    if (reachabilitySetting != null) {
                        C34106G5n.A00(c34106G5n, reachabilitySetting, f4f.A08, str2, false, false);
                        return;
                    }
                    str = "reachabilitySetting";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
        }
    }
}
