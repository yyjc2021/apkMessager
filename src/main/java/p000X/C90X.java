package p000X;

import android.net.Uri;
import android.util.SparseArray;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.rtc.rsys.sdk.OrcaRsysSdk;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.p116ui.emoji.model.EmojiSet;
import com.facebook.rsys.syncedclock.gen.SyncedClockCallbacks;
import com.facebook.rsys.syncedclock.helpers.RtcCallFetchServerTimePostResult;
import com.facebook.rtc.launch.CallStartOutcome;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.90X */
/* loaded from: classes5.dex */
public final class C90X implements C4LW {

    /* renamed from: $t */
    public final int f616$t;
    public final Object A00;
    public final Object A01;

    public C90X(Object obj, Object obj2, int i) {
        this.f616$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    public static void A00(C90X c90x, String str) {
        c90x.onFailure(new IllegalStateException(str));
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f616$t) {
            case 0:
                ((U9O) this.A01).onFailure(th);
                break;
            case 1:
                C24750yX.A0G(th, 0);
                ((InterfaceC22101Afj) this.A00).onError();
                break;
            case 3:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("MarketplaceCallingDataSource", AbstractC10760Rg.A0Z("Error fetching marketplace thread data for threadId: ", C18O.A0g((ThreadKey) this.A00)), th);
                break;
            case 4:
                C24750yX.A0G(th, 0);
                ((AbstractC62992t9) this.A01).setException(th);
                break;
            case 5:
                ((Function1) this.A00).invoke(new BTR(C206969rm.A00(), 2));
                break;
            case 6:
                ((C8II) this.A00).A0A = false;
                C197359Ri c197359Ri = (C197359Ri) this.A01;
                C197359Ri.A00(c197359Ri.A01, c197359Ri);
                break;
            case 7:
                C24750yX.A0G(th, 0);
                AD4 ad4 = (AD4) this.A01;
                ad4.A01 = C0RG.A00;
                ((InterfaceC22108Afq) this.A00).C1e(ad4);
                break;
            case 8:
                AbstractC165617oR.A0W(th).A06("OrcaRsysSdk", "Failed to start call via SDK - crashing app!", th);
                ((OrcaRsysSdk) this.A01).A01.post(new AQS(th));
                break;
            case 9:
                AbstractC165617oR.A0W(th).A06("OrcaRsysSdk", "Failed to start session via SDK", th);
                ((InterfaceC09350Kg) this.A00).resumeWith(null);
                break;
            case 10:
                SyncedClockCallbacks syncedClockCallbacks = (SyncedClockCallbacks) this.A01;
                if (syncedClockCallbacks != null) {
                    syncedClockCallbacks.sendErrorCallback();
                    break;
                } else {
                    C78343kV.A03.A05("RtcSyncedClock", "Missing callbacks for synced clock", C18N.A1Z());
                    break;
                }
            case 11:
                C78343kV.A03.A02("RtcSyncedClock", "Error from server when syncing clock", th, C18N.A1Z());
                ((C4LW) this.A01).onFailure(th);
                break;
            case 12:
                C24750yX.A0G(th, 0);
                C78343kV.A03.A02("RtcLauncherImpl", "joinMultiwayCall fail to get outcome of startMultiwayCallInternal", th, new Object[0]);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:458:0x0450  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        boolean z;
        EnumC78663l7 enumC78663l7;
        String str;
        HT4 ht4A0F;
        TreeJNI treeJNIA0O;
        Object obj2;
        HT4 ht4;
        HT4 ht4A0J;
        C194199El c194199El;
        C9HF c9hfA00;
        C9GL c9glA0x;
        C194719Gl c194719Gl;
        C194709Gk c194709GkA0w;
        C45902Lm8 c45902Lm8A0w;
        Long l;
        Long l2;
        HT4 ht42;
        HT4 ht4A0J2;
        HT4 ht43;
        HT4 ht4A0J3;
        HT4 ht4A0J4;
        switch (this.f616$t) {
            case 0:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                ((U9O) this.A01).CYH(null, (abstractC1519679d == null || (obj2 = abstractC1519679d.A03) == null) ? null : new C208519vY((C193889Dg) obj2));
                return;
            case 1:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 == null || (ht4 = (HT4) abstractC1519679d2.A03) == null || (ht4A0J = C18N.A0J(ht4, C194149Eg.class, -847746627, -794678048)) == null || (c194199El = (C194199El) AbstractC165607oQ.A0H(ht4A0J, C194199El.class, -810921363, -1278715211)) == null || (c9hfA00 = AbstractC202319il.A00(c194199El)) == null) {
                    ((InterfaceC22101Afj) this.A00).onError();
                    return;
                } else {
                    ((InterfaceC22101Afj) this.A00).CXn(c9hfA00);
                    return;
                }
            case 2:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                if (abstractC1519679d3 == null || (ht42 = (HT4) abstractC1519679d3.A03) == null || (ht4A0J2 = C18N.A0J(ht42, C194539Ft.class, -1169193045, 198837843)) == null) {
                    return;
                }
                C24750yX.A0C(ht4A0J2.A0c(-1299347219, C194529Fs.class, 277102064));
                HT4 ht4A0J5 = C18N.A0J(ht42, C194539Ft.class, -1169193045, 198837843);
                if (ht4A0J5 == null) {
                    throw AnonymousClass001.A0O();
                }
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) AbstractC165607oQ.A0x(ht4A0J5, C194529Fs.class, -1299347219, 277102064));
                C209409xW c209409xW = (C209409xW) this.A01;
                C24750yX.A0F(immutableListCopyOf);
                HashMap mapA0w = AnonymousClass001.A0w();
                C4GG c4ggA0e = C18N.A0e(immutableListCopyOf);
                while (c4ggA0e.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                    if (ht4A0V.A0t(96632902) != null) {
                        C56642gE c56642gE = Emoji.A02;
                        String strA0t = ht4A0V.A0t(96632902);
                        if (strA0t == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        int[] iArrA05 = C56642gE.A05();
                        String str2 = new String(iArrA05, 0, c56642gE.A06(iArrA05, C56642gE.A00(strA0t, iArrA05), false));
                        C56642gE.A04(iArrA05);
                        ImmutableList immutableListA0Z = ht4A0V.A0Z(523149226);
                        C24750yX.A0C(immutableListA0Z);
                        mapA0w.put(str2, immutableListA0Z);
                    }
                }
                for (EmojiSet emojiSet : AbstractC165627oS.A0y(c209409xW.A03).AKC()) {
                    if (!emojiSet.A00()) {
                        for (Emoji emoji : emojiSet.A03.A01) {
                            C56642gE c56642gE2 = Emoji.A02;
                            String strA00 = emoji.A00();
                            C24750yX.A0G(strA00, 0);
                            int[] iArrA052 = C56642gE.A05();
                            String str3 = new String(iArrA052, 0, c56642gE2.A06(iArrA052, C56642gE.A00(strA00, iArrA052), false));
                            C56642gE.A04(iArrA052);
                            List list = (List) mapA0w.get(str3);
                            if (C0DB.A00(list)) {
                                if (list == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                int size = list.size();
                                for (int i = 0; i < size; i++) {
                                    String strA0u = AbstractC93754aD.A0u(Locale.ENGLISH, C18N.A0w(list, i));
                                    int iCodePointAt = strA0u.codePointAt(0);
                                    SparseArray sparseArray = c209409xW.A02;
                                    Map mapSynchronizedMap = (Map) sparseArray.get(iCodePointAt);
                                    if (mapSynchronizedMap == null) {
                                        mapSynchronizedMap = Collections.synchronizedMap(C18N.A10());
                                        sparseArray.put(iCodePointAt, mapSynchronizedMap);
                                        if (mapSynchronizedMap == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                    }
                                    Set setA1B = (Set) mapSynchronizedMap.get(strA0u);
                                    if (setA1B == null) {
                                        setA1B = AbstractC165607oQ.A1B();
                                        mapSynchronizedMap.put(strA0u, setA1B);
                                    }
                                    setA1B.add(emoji);
                                }
                            }
                        }
                    }
                }
                return;
            case 3:
                AbstractC1519679d abstractC1519679d4 = (AbstractC1519679d) obj;
                C9GJ c9gjA0w = null;
                if (abstractC1519679d4 == null || (c194719Gl = (C194719Gl) abstractC1519679d4.A03) == null || (c194709GkA0w = c194719Gl.A0w()) == null || (c45902Lm8A0w = c194709GkA0w.A0w()) == null) {
                    c9glA0x = null;
                } else {
                    c9glA0x = c45902Lm8A0w.A0x();
                    c9gjA0w = c45902Lm8A0w.A0w();
                }
                AnonymousClass794 anonymousClass794 = (AnonymousClass794) this.A01;
                C145786rG c145786rG = new C145786rG();
                c145786rG.A01 = c9glA0x;
                c145786rG.A00 = c9gjA0w;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                anonymousClass794.A09(c145786rG);
                return;
            case 4:
                ((AbstractC62992t9) this.A00).set(obj);
                return;
            case 5:
                AbstractC1519679d abstractC1519679d5 = (AbstractC1519679d) obj;
                C24750yX.A0G(abstractC1519679d5, 0);
                Function1 function1 = (Function1) this.A00;
                HT4 ht44 = (HT4) abstractC1519679d5.A03;
                if (ht44 == null || (treeJNIA0O = ht44.A0O(C9GF.class, -184277173)) == null) {
                    z = false;
                } else {
                    z = true;
                    if (!treeJNIA0O.getBooleanValue(-926252626)) {
                    }
                }
                ImmutableList immutableListA0x = (ht44 == null || (ht4A0F = AbstractC165607oQ.A0F(ht44, C9GF.class, -184277173)) == null) ? null : AbstractC165607oQ.A0x(ht4A0F, C9GE.class, -588122831, -1336450736);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                if (z && immutableListA0x != null) {
                    C066307b c066307bA09 = AbstractC066207a.A09(0, immutableListA0x.size());
                    ArrayList arrayListA1R = AnonymousClass177.A1R(c066307bA09);
                    Iterator it = c066307bA09.iterator();
                    while (it.hasNext()) {
                        int iA00 = ((AbstractC09700Me) it).A00();
                        Integer[] numArrA00 = C0RG.A00(6);
                        int length = numArrA00.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 < length) {
                                Integer num = numArrA00[i2];
                                switch (num.intValue()) {
                                    case 1:
                                        str = "top-contributor";
                                        break;
                                    case 2:
                                        str = "rising-fan";
                                        break;
                                    case 3:
                                        str = "trending";
                                        break;
                                    case 4:
                                        str = "news";
                                        break;
                                    case 5:
                                        str = "topic";
                                        break;
                                    default:
                                        str = "double-heart";
                                        break;
                                }
                                if (str.equals(AbstractC165607oQ.A0G(immutableListA0x, iA00).A0t(3226745))) {
                                    switch (num.intValue()) {
                                        case 0:
                                            enumC78663l7 = EnumC78663l7.A0S;
                                            break;
                                        case 1:
                                            enumC78663l7 = EnumC78663l7.A1V;
                                            break;
                                        case 2:
                                            enumC78663l7 = EnumC78663l7.A1A;
                                            break;
                                        case 3:
                                            enumC78663l7 = EnumC78663l7.A1W;
                                            break;
                                        case 4:
                                            enumC78663l7 = EnumC78663l7.A0t;
                                            break;
                                        case 5:
                                            enumC78663l7 = EnumC78663l7.A1U;
                                            break;
                                        default:
                                            throw C18N.A16();
                                    }
                                } else {
                                    i2++;
                                }
                            } else {
                                enumC78663l7 = null;
                            }
                        }
                        arrayListA1R.add(Boolean.valueOf(arrayListA0t.add(new C194929Hh(null, enumC78663l7, C9YZ.A0B, null, String.valueOf(AbstractC165607oQ.A0G(immutableListA0x, iA00).A0l()), null, null, null, String.valueOf(AbstractC165607oQ.A0G(immutableListA0x, iA00).A0t(629233382)), 248, iA00))));
                    }
                }
                arrayListA0t.addAll(C206969rm.A00());
                function1.invoke(new BTR(arrayListA0t, 2));
                return;
            case 6:
                AbstractC1519679d abstractC1519679d6 = (AbstractC1519679d) obj;
                C8II c8ii = (C8II) this.A00;
                c8ii.A0A = false;
                if (abstractC1519679d6 == null || (ht43 = (HT4) abstractC1519679d6.A03) == null || (ht4A0J3 = C18N.A0J(ht43, C9F3.class, 1841525425, 178385879)) == null || (ht4A0J4 = C18N.A0J(ht4A0J3, C9F2.class, 96801, 1082548640)) == null) {
                    return;
                }
                c8ii.A03((CM9) ht4A0J3.A0h(CM9.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1829500859), (BOE) AbstractC165607oQ.A0H(ht4A0J4, BOE.class, -1266601551, 1536511779), Integer.valueOf(ht4A0J3.getIntValue(173778819)), ht4A0J3.A0t(98240899), ht4A0J3.getIntValue(-1140089659), ht4A0J3.getIntValue(-462657065));
                return;
            case 7:
                AD4 ad4 = (AD4) this.A01;
                ad4.A00 = (Uri) obj;
                ad4.A01 = C0RG.A0C;
                ((InterfaceC22108Afq) this.A00).C1Y(ad4);
                return;
            case 8:
                AbstractC198769aG abstractC198769aG = (AbstractC198769aG) obj;
                if (abstractC198769aG instanceof C90g) {
                    OrcaRsysSdk.A02((OrcaRsysSdk) this.A01, ((C90g) abstractC198769aG).A00, (Function1) this.A00);
                    return;
                }
                if (abstractC198769aG instanceof C9UK) {
                    A00(this, "User denied permissions");
                    return;
                }
                if (abstractC198769aG instanceof C9UJ) {
                    A00(this, "Required permissions missing");
                    return;
                } else if (abstractC198769aG instanceof C9UL) {
                    A00(this, "User not registered");
                    return;
                } else {
                    if (abstractC198769aG != null) {
                        throw C18N.A16();
                    }
                    A00(this, "RsysSdkHolder.rsysSdk.initCall returned a null InitCallResult!");
                    return;
                }
            case 9:
                AbstractC198769aG abstractC198769aG2 = (AbstractC198769aG) obj;
                if (abstractC198769aG2 instanceof C90g) {
                    OrcaRsysSdk.A02((OrcaRsysSdk) this.A01, ((C90g) abstractC198769aG2).A00, new C190528y9(this.A00, 34));
                    return;
                }
                if (abstractC198769aG2 instanceof C9UK) {
                    A00(this, "User denied permissions");
                    return;
                }
                if (abstractC198769aG2 instanceof C9UJ) {
                    A00(this, "Required permissions missing");
                    return;
                } else if (abstractC198769aG2 instanceof C9UL) {
                    A00(this, "User not registered");
                    return;
                } else {
                    if (abstractC198769aG2 != null) {
                        throw C18N.A16();
                    }
                    A00(this, "RsysSdkHolder.rsysSdk.initCall returned a null InitCallResult!");
                    return;
                }
            case 10:
                RtcCallFetchServerTimePostResult rtcCallFetchServerTimePostResult = (RtcCallFetchServerTimePostResult) obj;
                SyncedClockCallbacks syncedClockCallbacks = (SyncedClockCallbacks) this.A01;
                if (syncedClockCallbacks == null) {
                    C78343kV.A03.A05("RtcSyncedClock", "Missing callbacks for synced clock", new Object[0]);
                    return;
                }
                Long l3 = rtcCallFetchServerTimePostResult.serverTimeMs;
                if (l3 == null || (l = rtcCallFetchServerTimePostResult.requestTimeMs) == null || (l2 = rtcCallFetchServerTimePostResult.clientTimeMs) == null) {
                    C78343kV.A03.A06("RtcSyncedClock", "Invalid response from synced clock - missing param", new Object[0]);
                    return;
                } else {
                    syncedClockCallbacks.sendSuccessCallback(l2.longValue(), l.longValue(), l3.longValue(), 0L);
                    return;
                }
            case 11:
                if (obj == null) {
                    C78343kV.A03.A06("RtcSyncedClock", "Empty response from synced clock", C18N.A1Z());
                    return;
                } else {
                    ((C4LW) this.A01).onSuccess(obj);
                    return;
                }
            case 12:
                CallStartOutcome callStartOutcome = (CallStartOutcome) obj;
                C24750yX.A0G(callStartOutcome, 0);
                if (callStartOutcome.A00 != C8BI.A03) {
                    String str4 = callStartOutcome.A01;
                    if (str4 == null) {
                        str4 = "MultiwayCallFailed";
                    }
                    ((InterfaceC22230Ai8) this.A01).ATA(str4);
                    ((C186958qt) this.A00).A0C("join_multiway_call", str4);
                    return;
                }
                return;
            case 13:
                ((C72333Tz) this.A01).A02 = C72333Tz.A00((C1U4) obj, (HeroPlayerSetting) this.A00);
                return;
            default:
                return;
        }
    }
}
