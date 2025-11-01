package p000X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.links.api.VideoChatLink;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GBA {
    public Context A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public HM6 A06;

    public static final boolean A00(FbUserSession fbUserSession) {
        VideoChatLink videoChatLink = ((C40611px) AbstractC29061Hl.A06(fbUserSession, 66479)).A01;
        return "FRIEND_JOINUPS".equals(videoChatLink != null ? videoChatLink.A0J : "UNSET_OR_UNRECOGNIZED_ENUM_VALUE");
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x01a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ImmutableList A01(FbUserSession fbUserSession, ImmutableList immutableList) throws Resources.NotFoundException {
        String strA0f;
        int i;
        int i2;
        CharSequence charSequenceA0f;
        int i3;
        InterfaceC162277iT interfaceC162277iTA00;
        int i4;
        boolean zA0V = C24750yX.A0V(fbUserSession, immutableList);
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            InterfaceC36419HRz interfaceC36419HRz = (InterfaceC36419HRz) c4ggA0e.next();
            if (interfaceC36419HRz instanceof EYC) {
                EYC eyc = (EYC) interfaceC36419HRz;
                User user = eyc.A06;
                C24750yX.A0C(user);
                if (!user.A1s && user.A1m && user.A02() == C2MA.NOT_BLOCKED) {
                    Name name = user.A0a;
                    C1083956z c1083956zA00 = AbstractC1083856y.A00(name.A00());
                    if (c1083956zA00 != null) {
                        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                        C273418w.A0G(this.A02);
                        c1083656wA0c.A00 = GFZ.A00(fbUserSession, eyc).A0w();
                        C36571hz c36571hz = (C36571hz) C1C7.A02(null, fbUserSession, 16670);
                        AnonymousClass572 anonymousClass572 = new AnonymousClass572();
                        anonymousClass572.A02(AbstractC165627oS.A0o(this.A03));
                        anonymousClass572.A03(c36571hz.A0Q(user));
                        anonymousClass572.A03 = zA0V;
                        anonymousClass572.A00 = zA0V ? 1 : 0;
                        c1083656wA0c.A03 = anonymousClass572.A00();
                        c1083656wA0c.A03(c1083956zA00);
                        HRY hry = (HRY) C1C7.A02(null, fbUserSession, 98474);
                        C110015Ds c110015Ds = null;
                        C273418w.A0G(this.A02);
                        C8MC c8mcB4a = ((C4FH) C1C7.A02(null, fbUserSession, 65714)).B4a(ECF.A1H(user));
                        if (c8mcB4a != null) {
                            C273418w.A0G(this.A05);
                            Resources resourcesA0F = C18N.A0F(this.A00);
                            C1q6 c1q6A00 = c8mcB4a.A03.A00();
                            C24750yX.A0C(c1q6A00);
                            strA0f = null;
                            switch (c1q6A00.ordinal()) {
                                case 2:
                                case 3:
                                case 4:
                                    i4 = 2132035476;
                                    break;
                                case 6:
                                case 7:
                                    i4 = 2132035446;
                                    break;
                                case 8:
                                    i4 = 2132035455;
                                    break;
                                case 9:
                                    i4 = 2132035450;
                                    break;
                                case 11:
                                    i4 = 2132035462;
                                    break;
                            }
                            strA0f = resourcesA0F.getString(i4);
                        } else {
                            strA0f = null;
                        }
                        C273418w.A0G(this.A02);
                        C273418w.A0G(this.A02);
                        Number numberA0m = C18N.A0m(C18O.A0g(GFZ.A00(fbUserSession, eyc)), ((C35281GpO) hry).A08);
                        if (numberA0m != null) {
                            long jLongValue = numberA0m.longValue();
                            if (jLongValue > 0) {
                                strA0f = C18O.A0f(this.A00, Integer.valueOf((((int) jLongValue) / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) + 1), 2132032648);
                            }
                        }
                        if (strA0f != null || (user.A0C() && (strA0f = user.A1S) != null)) {
                            Integer num = C0RG.A00;
                            C24750yX.A0G(num, zA0V ? 1 : 0);
                            c110015Ds = new C110015Ds();
                            c110015Ds.A01 = strA0f;
                            c110015Ds.A00 = num;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                        c1083656wA0c.A02 = c110015Ds;
                        C273418w.A0G(this.A02);
                        HRY hry2 = (HRY) C1C7.A02(null, fbUserSession, 98474);
                        C273418w.A0G(this.A02);
                        String strA0g = C18O.A0g(GFZ.A00(fbUserSession, eyc));
                        Map map = ((C35281GpO) hry2).A09;
                        if (map.containsKey(strA0g)) {
                            Object obj = map.get(strA0g);
                            C24750yX.A0F(obj);
                            int iA01 = AnonymousClass001.A01(obj);
                            if (iA01 == zA0V) {
                                C34168GAj c34168GAj = (C34168GAj) AbstractC272018e.A05(99811);
                                Context context = this.A00;
                                if (A00(fbUserSession)) {
                                    i = 2132032644;
                                } else {
                                    C273418w.A0G(this.A04);
                                    i = 2132032641;
                                }
                                CharSequence text = context.getText(i);
                                C24750yX.A0C(text);
                                c34168GAj.A03 = text;
                                c34168GAj.A01 = AbstractC165627oS.A0o(this.A03);
                                C273418w.A0G(this.A02);
                                String str = name.displayName;
                                boolean zA00 = A00(fbUserSession);
                                Context context2 = this.A00;
                                if (str == null) {
                                    if (zA00) {
                                        i3 = 2132032642;
                                    } else {
                                        C273418w.A0G(this.A04);
                                        i3 = 2132032640;
                                    }
                                    charSequenceA0f = context2.getText(i3);
                                } else {
                                    if (zA00) {
                                        i2 = 2132032643;
                                    } else {
                                        C273418w.A0G(this.A04);
                                        i2 = 2132032638;
                                    }
                                    charSequenceA0f = C18O.A0f(context2, str, i2);
                                }
                                C24750yX.A0C(charSequenceA0f);
                                c34168GAj.A02 = charSequenceA0f;
                                c34168GAj.A00 = new Gw6(6, eyc, this, fbUserSession);
                                interfaceC162277iTA00 = c34168GAj.A00();
                            } else if (iA01 == 2) {
                                CharSequence text2 = this.A00.getText(2132032649);
                                GwI gwI = new GwI(eyc, this, 9);
                                C109415Bk c109415Bk = new C109415Bk();
                                Preconditions.checkNotNull(text2);
                                c109415Bk.A01 = text2;
                                c109415Bk.A02 = zA0V;
                                c109415Bk.A00 = gwI;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                interfaceC162277iTA00 = c109415Bk;
                            } else {
                                if (iA01 != 3) {
                                    throw AbstractC10760Rg.A03("Invalid contact state: ", iA01);
                                }
                                Context context3 = this.A00;
                                interfaceC162277iTA00 = C109255Au.A01(context3.getDrawable(C01892.fb_ic_checkmark_filled_20), null, C18N.A0t(context3, 2132032636), context3.getColor(R.color.white));
                            }
                            c1083656wA0c.A06(AbstractC93734aB.A0y(interfaceC162277iTA00));
                            c1083656wA0c.A05(AbstractC165627oS.A0o(this.A03));
                            InterfaceC163557ke interfaceC163557keA00 = c1083656wA0c.A00();
                            if (interfaceC163557keA00 != null) {
                                builder.add((Object) interfaceC163557keA00);
                            } else {
                                continue;
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return C1C4.A01(builder);
    }
}
