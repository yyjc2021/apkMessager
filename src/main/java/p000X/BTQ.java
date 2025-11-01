package p000X;

import android.content.Context;
import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import fxcache.model.FxCalAccountLinkageInfo;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes6.dex */
public final class BTQ extends C0JW {

    /* renamed from: $t */
    public final int f1119$t;
    public Object A00;
    public Object A01;
    public Object A02;

    public static boolean A00(int i, Object obj) {
        return (obj instanceof BTQ) && ((BTQ) obj).f1119$t == i;
    }

    public final C37936I1g A01() {
        EnumC39737Iu6 enumC39737Iu6;
        C37936I1g c37936I1g = new C37936I1g();
        c37936I1g.A02 = (CharSequence) this.A02;
        Number number = (Number) this.A00;
        ((JSV) c37936I1g).A00 = number != null ? number.intValue() : Integer.MAX_VALUE;
        int iA01 = AnonymousClass001.A01(this.A01);
        if (iA01 == 0) {
            enumC39737Iu6 = EnumC39737Iu6.A03;
        } else {
            if (iA01 != 1) {
                throw C18N.A16();
            }
            enumC39737Iu6 = EnumC39737Iu6.A02;
        }
        c37936I1g.A00 = enumC39737Iu6;
        return c37936I1g;
    }

    /* JADX WARN: Removed duplicated region for block: B:223:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:268:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:270:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:271:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:272:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:273:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:275:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:276:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:278:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:293:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:299:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        int i;
        int i2;
        int i3;
        BTQ btq;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        BTQ btq2;
        Object obj8;
        Object obj9;
        BTQ btq3;
        Object obj10;
        Object obj11;
        switch (this.f1119$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i2 = 0;
                if (A00(i2, obj)) {
                    return false;
                }
                btq = (BTQ) obj;
                if (!C24750yX.areEqual(this.A00, btq.A00)) {
                    return false;
                }
                obj4 = this.A01;
                obj5 = btq.A01;
                if (!C24750yX.areEqual(obj4, obj5)) {
                    return false;
                }
                obj6 = this.A02;
                obj7 = btq.A02;
                return C24750yX.areEqual(obj6, obj7);
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                if (!A00(i, obj)) {
                    return false;
                }
                btq2 = (BTQ) obj;
                if (!C24750yX.areEqual(this.A00, btq2.A00)) {
                    return false;
                }
                obj8 = this.A02;
                obj9 = btq2.A02;
                if (C24750yX.areEqual(obj8, obj9)) {
                    return false;
                }
                obj6 = this.A01;
                obj7 = btq2.A01;
                if (C24750yX.areEqual(obj6, obj7)) {
                }
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                i3 = 2;
                if (A00(i3, obj)) {
                    return false;
                }
                btq3 = (BTQ) obj;
                if (!C24750yX.areEqual(this.A02, btq3.A02)) {
                    return false;
                }
                obj10 = this.A01;
                obj11 = btq3.A01;
                if (!C24750yX.areEqual(obj10, obj11)) {
                    return false;
                }
                obj6 = this.A00;
                obj7 = btq3.A00;
                if (C24750yX.areEqual(obj6, obj7)) {
                }
                break;
            case 3:
                if (this == obj) {
                    return true;
                }
                i = 3;
                if (!A00(i, obj)) {
                }
                break;
            case 4:
                if (this == obj) {
                    return true;
                }
                if (!A00(4, obj)) {
                    return false;
                }
                btq = (BTQ) obj;
                if (this.A00 != btq.A00) {
                    return false;
                }
                obj4 = this.A01;
                obj5 = btq.A01;
                if (!C24750yX.areEqual(obj4, obj5)) {
                }
                break;
            case 5:
                if (this == obj) {
                    return true;
                }
                if (!A00(5, obj)) {
                    return false;
                }
                BTQ btq4 = (BTQ) obj;
                if (this.A00 != btq4.A00 || this.A01 != btq4.A01) {
                    return false;
                }
                obj2 = this.A02;
                obj3 = btq4.A02;
                return obj2 != obj3;
            case 6:
            case 17:
            default:
                return super.equals(obj);
            case 7:
                if (this == obj) {
                    return true;
                }
                i2 = 7;
                if (A00(i2, obj)) {
                }
                break;
            case 8:
                if (this == obj) {
                    return true;
                }
                if (!A00(8, obj)) {
                    return false;
                }
                btq = (BTQ) obj;
                if (!C24750yX.areEqual(this.A01, btq.A01)) {
                    return false;
                }
                obj4 = this.A00;
                obj5 = btq.A00;
                if (!C24750yX.areEqual(obj4, obj5)) {
                }
                break;
            case 9:
                if (this == obj) {
                    return true;
                }
                i3 = 9;
                if (A00(i3, obj)) {
                }
                break;
            case 10:
                if (this == obj) {
                    return true;
                }
                i3 = 10;
                if (A00(i3, obj)) {
                }
                break;
            case 11:
                if (this == obj) {
                    return true;
                }
                i2 = 11;
                if (A00(i2, obj)) {
                }
                break;
            case 12:
                if (this == obj) {
                    return true;
                }
                i2 = 12;
                if (A00(i2, obj)) {
                }
                break;
            case 13:
                if (this == obj) {
                    return true;
                }
                if (!A00(13, obj)) {
                    return false;
                }
                btq2 = (BTQ) obj;
                if (this.A02 != btq2.A02) {
                    return false;
                }
                obj8 = this.A00;
                obj9 = btq2.A00;
                if (C24750yX.areEqual(obj8, obj9)) {
                }
                break;
            case 14:
                if (this == obj) {
                    return true;
                }
                i = 14;
                if (!A00(i, obj)) {
                }
                break;
            case 15:
                if (this == obj) {
                    return true;
                }
                i3 = 15;
                if (A00(i3, obj)) {
                }
                break;
            case 16:
                if (this == obj) {
                    return true;
                }
                if (!A00(16, obj)) {
                    return false;
                }
                BTQ btq5 = (BTQ) obj;
                if (!C24750yX.areEqual(this.A00, btq5.A00) || !C24750yX.areEqual(this.A02, btq5.A02)) {
                    return false;
                }
                obj2 = this.A01;
                obj3 = btq5.A01;
                if (obj2 != obj3) {
                }
                break;
            case 18:
                if (this == obj) {
                    return true;
                }
                if (!A00(18, obj)) {
                    return false;
                }
                btq3 = (BTQ) obj;
                obj10 = this.A02;
                obj11 = btq3.A02;
                if (!C24750yX.areEqual(obj10, obj11)) {
                }
                break;
            case 19:
                if (this == obj) {
                    return true;
                }
                if (!A00(19, obj)) {
                    return false;
                }
                btq3 = (BTQ) obj;
                if (!C24750yX.areEqual(this.A01, btq3.A01)) {
                    return false;
                }
                obj10 = this.A02;
                obj11 = btq3.A02;
                if (!C24750yX.areEqual(obj10, obj11)) {
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0102 A[PHI: r0 r2
      0x0102: PHI (r0v56 java.lang.Object) = 
      (r0v7 java.lang.Object)
      (r0v25 java.lang.Object)
      (r0v30 java.lang.Object)
      (r0v41 java.lang.Object)
      (r0v44 java.lang.Object)
      (r0v47 java.lang.Object)
      (r0v50 java.lang.Object)
      (r0v55 java.lang.Object)
      (r0v57 java.lang.Object)
     binds: [B:65:0x00fa, B:53:0x0098, B:58:0x00c0, B:46:0x004d, B:45:0x003d, B:44:0x002d, B:63:0x00d2, B:42:0x0013, B:52:0x0093] A[DONT_GENERATE, DONT_INLINE]
      0x0102: PHI (r2v14 int) = (r2v1 int), (r2v4 int), (r2v5 int), (r2v7 int), (r2v8 int), (r2v9 int), (r2v10 int), (r2v11 int), (r2v15 int) binds: [B:65:0x00fa, B:53:0x0098, B:58:0x00c0, B:46:0x004d, B:45:0x003d, B:44:0x002d, B:63:0x00d2, B:42:0x0013, B:52:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int hashCode() {
        int iA00;
        int iA02;
        Object obj;
        int iA06;
        Object obj2;
        String str;
        int iA002;
        int iA003;
        Object obj3;
        switch (this.f1119$t) {
            case 0:
                iA003 = C18N.A06(this.A00);
                obj3 = this.A01;
                iA002 = C18N.A07(obj3, iA003);
                iA02 = iA002 * 31;
                obj = this.A02;
                return iA02 + iA00;
            case 1:
            case 3:
            case 14:
                iA02 = AnonymousClass002.A03(this.A02, C18N.A06(this.A00));
                obj = this.A01;
                return iA02 + iA00;
            case 2:
                iA06 = C18N.A06(this.A02);
                obj2 = this.A01;
                iA02 = (iA06 + obj2.hashCode()) * 31;
                obj = this.A00;
                return iA02 + iA00;
            case 4:
                iA02 = AnonymousClass002.A03(this.A01, C18N.A06(this.A00));
                obj = this.A02;
                return iA02 + iA00;
            case 5:
                iA02 = AnonymousClass002.A03(this.A01, C18N.A06(this.A00));
                obj = this.A02;
                return iA02 + iA00;
            case 6:
            case 17:
            default:
                return super.hashCode();
            case 7:
                iA02 = AnonymousClass002.A03(this.A01, C18N.A06(this.A00));
                obj = this.A02;
                return iA02 + iA00;
            case 8:
                iA003 = AnonymousClass001.A00(this.A01) * 31;
                obj3 = this.A00;
                iA002 = C18N.A07(obj3, iA003);
                iA02 = iA002 * 31;
                obj = this.A02;
                return iA02 + iA00;
            case 9:
                iA06 = C18N.A06(this.A02);
                obj2 = this.A01;
                iA02 = (iA06 + obj2.hashCode()) * 31;
                obj = this.A00;
                return iA02 + iA00;
            case 10:
                iA02 = AnonymousClass002.A03(this.A01, C18N.A06(this.A02));
                obj = this.A00;
                iA00 = obj != null ? 0 : obj.hashCode();
                return iA02 + iA00;
            case 11:
                iA002 = (AnonymousClass001.A00(this.A00) * 31) + AbstractC93734aB.A02(this.A01);
                iA02 = iA002 * 31;
                obj = this.A02;
                return iA02 + iA00;
            case 12:
                iA02 = AnonymousClass002.A03(this.A01, C18N.A06(this.A00));
                obj = this.A02;
                return iA02 + iA00;
            case 13:
                int iA01 = AnonymousClass001.A01(this.A02);
                switch (iA01) {
                    case 1:
                        str = "LOADING";
                        break;
                    case 2:
                        str = "LOADED";
                        break;
                    default:
                        str = "INIT";
                        break;
                }
                iA02 = AnonymousClass002.A03(this.A00, AbstractC22353AkE.A04(str, iA01) * 31);
                obj = this.A01;
                if (obj != null) {
                }
                return iA02 + iA00;
            case 15:
                iA06 = C18N.A06(this.A02);
                obj2 = this.A01;
                iA02 = (iA06 + obj2.hashCode()) * 31;
                obj = this.A00;
                return iA02 + iA00;
            case 16:
                iA02 = ((AnonymousClass001.A00(this.A00) * 31) + AbstractC93734aB.A02(this.A02)) * 31;
                Integer num = (Integer) this.A01;
                iA00 = C18Q.A03(num, AbstractC33339Fnu.A00(num));
                return iA02 + iA00;
            case 18:
                iA02 = C18N.A06(this.A02);
                obj = this.A00;
                return iA02 + iA00;
            case 19:
                iA00 = ((AnonymousClass001.A00(this.A01) * 31) + AnonymousClass001.A00(this.A02)) * 31;
                iA02 = AbstractC93734aB.A02(this.A00);
                return iA02 + iA00;
        }
    }

    public String toString() {
        StringBuilder sbA0k;
        Object obj;
        switch (this.f1119$t) {
            case 18:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("FloatingGridViewModel(items=");
                sbA0k.append(this.A02);
                sbA0k.append(AbstractC165597oP.A00(249));
                obj = this.A00;
                break;
            case 19:
            case 20:
            default:
                return super.toString();
            case 21:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("LinkSetupResult(info=");
                sbA0k.append(this.A00);
                sbA0k.append(", link=");
                sbA0k.append(this.A01);
                sbA0k.append(", socket=");
                obj = this.A02;
                break;
        }
        return AnonymousClass001.A0a(obj, sbA0k);
    }

    public BTQ(Set set, Set set2, int i) {
        this.f1119$t = 1;
        set = (i & 1) != 0 ? AnonymousClass001.A0x() : set;
        set2 = (i & 2) != 0 ? AnonymousClass001.A0x() : set2;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f1119$t = 1;
        C24750yX.A0H(set, 1, set2);
        this.A00 = set;
        this.A02 = set2;
        this.A01 = concurrentHashMap;
    }

    public BTQ(List list, Map map, Map map2, DefaultConstructorMarker defaultConstructorMarker, int i, int i2) {
        this.f1119$t = 0;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        C17700kr c17700kr = C17700kr.A00;
        this.f1119$t = 0;
        C24750yX.A0G(c17700kr, 3);
        this.A00 = linkedHashMapA10;
        this.A01 = linkedHashMapA102;
        this.A02 = c17700kr;
    }

    public BTQ(Map map, Map map2) {
        this.f1119$t = 9;
        C47R[] c47rArr = FxCalAccountLinkageInfo.A03;
        FxCalAccountLinkageInfo fxCalAccountLinkageInfo = new FxCalAccountLinkageInfo(C17700kr.A00, C2WR.A0D, System.currentTimeMillis());
        this.f1119$t = 9;
        this.A02 = map;
        this.A01 = fxCalAccountLinkageInfo;
        this.A00 = map2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTQ(int i) {
        this();
        this.f1119$t = i;
        switch (i) {
            case 0:
                this((List) null, (Map) null, (Map) null, (DefaultConstructorMarker) null, 7, 0);
                break;
            case 1:
                this((Set) null, (Set) null, 7);
                break;
            case 2:
                this((C46104LqI) null, (List) null, (Map) null, (DefaultConstructorMarker) null, 7, 2);
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            default:
                break;
            case 8:
                this.f1119$t = 8;
                C17700kr c17700kr = C17700kr.A00;
                this((ThreadKey) null, (List) c17700kr, (List) c17700kr);
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTQ(H6D h6d, HOV hov) {
        this(h6d, hov, new C28393DZe());
        this.f1119$t = 17;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public BTQ(ThreadKey threadKey, List list, int i) {
        this((i & 1) != 0 ? null : threadKey, (i & 2) != 0 ? C17700kr.A00 : list, (List) C17700kr.A00);
        this.f1119$t = 8;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTQ(CharSequence charSequence, Integer num, int i) {
        this(charSequence, (Integer) null, (i & 4) != 0 ? C0RG.A01 : num);
        this.f1119$t = 6;
    }

    public BTQ(C46104LqI c46104LqI, List list, Map map, DefaultConstructorMarker defaultConstructorMarker, int i, int i2) {
        this.f1119$t = 2;
        C17700kr c17700kr = C17700kr.A00;
        C46104LqI c46104LqI2 = new C46104LqI(c17700kr, false);
        C08540Fu c08540FuA0E = C05A.A0E();
        this.f1119$t = 2;
        C18P.A1J(c17700kr, c08540FuA0E);
        this.A02 = c17700kr;
        this.A01 = c46104LqI2;
        this.A00 = c08540FuA0E;
    }

    public BTQ(TriState triState, ThreadKey threadKey, List list) {
        this.f1119$t = 4;
        C24750yX.A0G(threadKey, 3);
        this.A00 = triState;
        this.A01 = list;
        this.A02 = threadKey;
    }

    public BTQ(ThreadKey threadKey, List list, List list2) {
        this.f1119$t = 8;
        C24750yX.A0G(list, 2);
        this.A01 = threadKey;
        this.A00 = list;
        this.A02 = list2;
    }

    public BTQ(C23885BPm c23885BPm, ImmutableList immutableList, Integer num) {
        this.f1119$t = 16;
        C24750yX.A0G(num, 3);
        this.A00 = immutableList;
        this.A02 = c23885BPm;
        this.A01 = num;
    }

    public BTQ(CharSequence charSequence, Integer num, Integer num2) {
        this.f1119$t = 6;
        C18P.A1J(charSequence, num2);
        this.A02 = charSequence;
        this.A00 = num;
        this.A01 = num2;
    }

    public BTQ(G65 g65, List list, List list2) {
        this.f1119$t = 15;
        this.A02 = list;
        this.A01 = list2;
        this.A00 = g65;
    }

    public BTQ(Note note, C56K c56k, User user) {
        this.f1119$t = 10;
        this.A02 = user;
        this.A01 = c56k;
        this.A00 = note;
    }

    public BTQ(List list, List list2, Set set) {
        this.f1119$t = 14;
        this.A00 = list;
        this.A02 = list2;
        this.A01 = set;
    }

    public BTQ(EnumC41571rt enumC41571rt, EnumC41571rt enumC41571rt2, EnumC41571rt enumC41571rt3) {
        this.f1119$t = 5;
        this.A00 = enumC41571rt;
        this.A01 = enumC41571rt2;
        this.A02 = enumC41571rt3;
    }

    public BTQ(H6D h6d, HOV hov, HOV hov2) {
        this.f1119$t = 17;
        this.A00 = h6d;
        this.A01 = hov;
        this.A02 = hov2;
    }

    public BTQ(Object obj, Object obj2, List list) {
        this.f1119$t = 11;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = list;
    }

    public BTQ(Object obj, List list, Map map) {
        this.f1119$t = 3;
        this.A00 = obj;
        this.A02 = map;
        this.A01 = list;
    }

    public BTQ(C22456Alw c22456Alw, BSa bSa, C23960BSx c23960BSx) {
        this.f1119$t = 7;
        C24750yX.A0J(bSa, c23960BSx);
        this.A00 = c22456Alw;
        this.A01 = bSa;
        this.A02 = c23960BSx;
    }

    public BTQ(AbstractC52734PsS abstractC52734PsS, QR6 qr6, InterfaceC44567Kyn interfaceC44567Kyn) {
        this.f1119$t = 21;
        C24750yX.A0J(abstractC52734PsS, interfaceC44567Kyn);
        this.A00 = qr6;
        this.A01 = abstractC52734PsS;
        this.A02 = interfaceC44567Kyn;
    }

    public BTQ(Context context, FbUserSession fbUserSession, Message message) {
        this.f1119$t = 12;
        C24750yX.A0G(context, 1);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = message;
    }

    public BTQ(ThreadSummary threadSummary, ImmutableList immutableList, Integer num) {
        this.f1119$t = 13;
        C24750yX.A0G(num, 1);
        this.A02 = num;
        this.A00 = immutableList;
        this.A01 = threadSummary;
    }

    public BTQ(C186318pn c186318pn, List list) {
        this.f1119$t = 18;
        this.A02 = list;
        this.A00 = c186318pn;
        this.A01 = AnonymousClass016.A01(new C50888OgQ(this, 10));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTQ() {
        this(19, null, new Pair(C18N.A0g(), EnumC105054wK.A2g), AbstractC22354AkF.A0r());
        this.f1119$t = 19;
    }

    public BTQ(int i, Object obj, Object obj2, Object obj3) {
        this.f1119$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = obj3;
    }
}
