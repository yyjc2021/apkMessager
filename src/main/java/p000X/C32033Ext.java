package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.rtc.links.api.VideoChatLinkRingableParticipant;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ext, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32033Ext extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public HQB A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Map A05;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A06;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A07;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A09;

    public C32033Ext() {
        super("RoomLobbyRingableUserList");
    }

    public static C31856EuV A05(C41681s6 c41681s6) {
        C32033Ext c32033Ext = new C32033Ext();
        C31856EuV c31856EuV = new C31856EuV(c32033Ext, c41681s6, 0, 0);
        c31856EuV.A03 = new String[]{"colorScheme", "fbUserSession", "isCallConnected", "isExpanded", "isRoomCreatorLobby", "linkRingableParticipants", "listener", "lobbyTitle", "participantStates", "shouldShortenCollapsedCount"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(10);
        c31856EuV.A02 = bitSetA1D;
        c31856EuV.A01 = c32033Ext;
        c31856EuV.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31856EuV;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        boolean z;
        switch (c89744Gn.A01) {
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -210189502:
                C41681s6 c41681s6 = c89744Gn.A00.A00;
                MotionEvent motionEvent = ((C112665Pu) obj).A00;
                GestureDetector gestureDetector = ((C32093Eyr) AbstractC165617oR.A0K(c41681s6)).A00;
                C18P.A1J(motionEvent, gestureDetector);
                gestureDetector.onTouchEvent(motionEvent);
                z = true;
                break;
            case 1296908961:
                C112665Pu c112665Pu = (C112665Pu) obj;
                C41681s6 c41681s62 = c89744Gn.A00.A00;
                View view = c112665Pu.A01;
                MotionEvent motionEvent2 = c112665Pu.A00;
                GestureDetector gestureDetector2 = ((C32093Eyr) AbstractC165617oR.A0K(c41681s62)).A01;
                C18Q.A0W(view, motionEvent2, gestureDetector2);
                if (!AbstractC22354AkF.A1Z(view)) {
                    gestureDetector2.onTouchEvent(motionEvent2);
                }
                z = false;
                break;
            case 1530018698:
                HQB hqb = ((C32033Ext) c89744Gn.A00.A01).A01;
                C24750yX.A0G(hqb, 1);
                hqb.C43();
                return null;
            default:
                return null;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0089  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        int i;
        C26T c26t;
        C1GB c1gbA2N;
        Object obj;
        boolean z;
        String strA0r;
        int i2;
        int iIntValue;
        ImmutableList immutableList = this.A03;
        Map map = this.A05;
        MigColorScheme migColorScheme = this.A02;
        HQB hqb = this.A01;
        boolean z2 = this.A07;
        String str = this.A04;
        boolean z3 = this.A09;
        boolean z4 = this.A08;
        boolean z5 = this.A06;
        FbUserSession fbUserSession = this.A00;
        AbstractC93764aE.A0k(0, c41681s6, migColorScheme, hqb);
        C24750yX.A0G(str, 6);
        C24750yX.A0G(fbUserSession, 10);
        C271918d c271918dA00 = C271918d.A00(82425);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 16670);
        if (immutableList == null || immutableList.isEmpty()) {
            return null;
        }
        ArrayList arrayListA1S = AnonymousClass177.A1S(immutableList);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            VideoChatLinkRingableParticipant videoChatLinkRingableParticipant = (VideoChatLinkRingableParticipant) it.next();
            C24750yX.A0F(videoChatLinkRingableParticipant);
            C36571hz c36571hz = (C36571hz) c29931LmA0L.get();
            CUC cuc = (CUC) c271918dA00.get();
            if (map == null || (obj = map.get(videoChatLinkRingableParticipant.A00.A17)) == null) {
                obj = C1q6.UNKNOWN;
            }
            Object obj2 = C1q6.CONTACTING;
            if (obj != obj2) {
                z = obj == C1q6.RINGING;
            }
            ImmutableList.Builder builder = ImmutableList.builder();
            if (!z && z5) {
                CharSequence charSequenceA0K = c41681s6.A0K(2132024809);
                builder.add((Object) AbstractC22770ArN.A00(new GwI(hqb, videoChatLinkRingableParticipant, 8), migColorScheme, charSequenceA0K, charSequenceA0K.toString()));
            }
            ImmutableList immutableListA01 = C1C4.A01(builder);
            if (obj == obj2) {
                i2 = 2132024807;
            } else if (obj == C1q6.RINGING) {
                i2 = 2132024810;
            } else {
                Integer num = videoChatLinkRingableParticipant.A01;
                if (num != null && (iIntValue = num.intValue()) > 0) {
                    long seconds = TimeUnit.MILLISECONDS.toSeconds(cuc.A00.now()) - iIntValue;
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    int minutes = (int) timeUnit.toMinutes(seconds);
                    int hours = (int) timeUnit.toHours(seconds);
                    if (seconds < 180) {
                        strA0r = cuc.A02.getString(2132024811);
                    } else {
                        long j = minutes;
                        long minutes2 = TimeUnit.HOURS.toMinutes(1L);
                        HT1 ht1 = cuc.A02;
                        strA0r = j < minutes2 ? AbstractC22360AkL.A0r(ht1, minutes, R.plurals._name_removed__res_0x7f120062) : AbstractC22360AkL.A0r(ht1, hours, R.plurals._name_removed__res_0x7f120061);
                    }
                    C24750yX.A0C(strA0r);
                } else if (videoChatLinkRingableParticipant.A02.equals("GENERIC") && z4) {
                    i2 = 2132024808;
                } else {
                    strA0r = null;
                }
                C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                User user = videoChatLinkRingableParticipant.A00;
                c1083656wA0c.A08(AbstractC22353AkE.A0z(user));
                ECG.A1N(c1083656wA0c, user.A17);
                c1083656wA0c.A07(strA0r);
                c1083656wA0c.A05(migColorScheme);
                c1083656wA0c.A06(immutableListA01);
                c1083656wA0c.A08 = c36571hz.A0K(user.A0n);
                arrayListA1S.add(AbstractC22353AkE.A0W(c1083656wA0c));
            }
            strA0r = c41681s6.A0P(i2);
            C1083656w c1083656wA0c2 = AbstractC22352AkD.A0c();
            User user2 = videoChatLinkRingableParticipant.A00;
            c1083656wA0c2.A08(AbstractC22353AkE.A0z(user2));
            ECG.A1N(c1083656wA0c2, user2.A17);
            c1083656wA0c2.A07(strA0r);
            c1083656wA0c2.A05(migColorScheme);
            c1083656wA0c2.A06(immutableListA01);
            c1083656wA0c2.A08 = c36571hz.A0K(user2.A0n);
            arrayListA1S.add(AbstractC22353AkE.A0W(c1083656wA0c2));
        }
        if (z2) {
            i = 200;
        } else {
            i = 3;
            if (z3) {
                i = 2;
            }
        }
        ImmutableList immutableListA00 = AbstractC07670Bu.A00(AbstractC12100Xa.A0p(arrayListA1S, i));
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        if (z2) {
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A11(14.0f);
            anonymousClass273A01.A2U();
            C26u c26uA012 = C26D.A01(c41681s6, null, 0);
            c26uA012.A0w(26.0f);
            Gw3 gw3 = new Gw3(hqb, 8);
            C31893EvK c31893EvK = new C31893EvK();
            c31893EvK.A00 = fbUserSession;
            c31893EvK.A02 = migColorScheme;
            c31893EvK.A01 = gw3;
            anonymousClass273A01.A2P(AbstractC165617oR.A0G(c26uA012, c31893EvK));
            C2HE c2heA0i = AbstractC22359AkK.A0i(c41681s6, str, false);
            c2heA0i.A2X();
            c2heA0i.A2U();
            c2heA0i.A0K();
            c2heA0i.A2Q();
            c2heA0i.A0R();
            AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
            c2heA0i.A22(anonymousClass277, 0);
            c2heA0i.A2g(2);
            c2heA0i.A1t(anonymousClass277, 60.0f);
            c2heA0i.A2p(migColorScheme);
            anonymousClass273A01.A2O(c2heA0i);
            AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
            c26uA01.A0N();
            C2Sd c2SdA05 = C2SV.A05(c41681s6);
            AbstractC22352AkD.A1I(c41681s6);
            C22600AoJ c22600AoJ = new C22600AoJ();
            c22600AoJ.A00 = fbUserSession;
            ECJ.A0n(c22600AoJ).add(immutableListA00);
            c2SdA05.A2W(c22600AoJ);
            c2SdA05.A2a(true);
            c2SdA05.A01.A0a = false;
            c2SdA05.A0K();
            c2SdA05.A2V(c41681s6.A0E(C32033Ext.class, "RoomLobbyRingableUserList", 1296908961));
            c1gbA2N = c2SdA05.A2N();
        } else {
            c26uA01.A2S(EnumC49622Gn.FLEX_END);
            c26uA01.A1i(c41681s6.A0E(C32033Ext.class, "RoomLobbyRingableUserList", -210189502));
            c26uA01.A1B(2);
            int size = immutableList.size();
            C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
            if (size <= (z3 ? 2 : 3)) {
                c26t = null;
            } else {
                C26u c26uA0Q = AbstractC22353AkE.A0Q(c41681s6, 0);
                c26uA0Q.A0r(10.0f);
                AbstractC22354AkF.A1H(c26uA0Q, c41681s6, C32033Ext.class, "RoomLobbyRingableUserList", 1530018698);
                C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
                c49312FhA05.A2S(AbstractC22356AkH.A09(EnumC34131dQ.A1w, c45761zk, migColorScheme));
                c49312FhA05.A0p(20.0f);
                c49312FhA05.A0a(20.0f);
                c26uA0Q.A2O(c49312FhA05);
                C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
                c2heA0o.A2Z();
                c2heA0o.A2p(migColorScheme);
                c2heA0o.A2q(AbstractC165617oR.A0u(c41681s6, Integer.valueOf(size), 2132020145));
                c2heA0o.A2U();
                AbstractC165607oQ.A1L(c26uA0Q, c2heA0o);
                c26t = c26uA0Q.A00;
            }
            c26uA01.A2P(c26t);
            C26u c26uA013 = C26D.A01(c41681s6, null, 0);
            C4GG c4ggA0e = C18N.A0e(immutableListA00);
            while (c4ggA0e.hasNext()) {
                InterfaceC163557ke interfaceC163557ke = (InterfaceC163557ke) c4ggA0e.next();
                C58H c58hA05 = C58G.A05(c41681s6);
                c58hA05.A2P(interfaceC163557ke);
                c58hA05.A1B(1);
                c26uA013.A2P(c58hA05.A2N());
            }
            c1gbA2N = c26uA013.A00;
        }
        return AbstractC165607oQ.A0X(c26uA01, c1gbA2N);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C32093Eyr();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C32093Eyr c32093Eyr = (C32093Eyr) abstractC64162vT;
        HQB hqb = this.A01;
        ImmutableList immutableList = this.A03;
        boolean z = this.A09;
        AbstractC93754aD.A1L(c41681s6, hqb);
        Context context = c41681s6.A0C;
        GestureDetector gestureDetector = new GestureDetector(context, new EXq(hqb, immutableList, z));
        GestureDetector gestureDetector2 = new GestureDetector(context, new C56489SAd(hqb, 1));
        c32093Eyr.A00 = gestureDetector;
        c32093Eyr.A01 = gestureDetector2;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, Boolean.valueOf(this.A06), Boolean.valueOf(this.A07), Boolean.valueOf(this.A08), this.A03, this.A01, this.A04, this.A05, Boolean.valueOf(this.A09)};
    }
}
