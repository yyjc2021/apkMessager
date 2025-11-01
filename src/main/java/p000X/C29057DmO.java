package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.avatar.coinflip.repository.AvatarCoinFlipAssetsDownloader;
import com.facebook.messaging.avatar.coinflip.repository.AvatarCoinFlipRepository;
import com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.data.EbIrbBackupProgressApi;
import com.facebook.messaging.encryptedbackups.setting.viewdata.EncryptedBackupsSettingFragmentViewData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummaryRepository;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.p104rp.platform.metaai.rsys.voicestate.CurrentFacts;
import com.facebook.p104rp.platform.metaai.rsys.voicestate.VisualCanvas;
import com.facebook.presence.note.p096ui.creation.NotesCreationFragment;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.xapp.messaging.powerups.avatars.repository.datasource.AvatarPowerUpArtifactoSource;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.DmO */
/* loaded from: classes6.dex */
public final class C29057DmO extends C0NU implements Function3 {

    /* renamed from: $t */
    public final int f1477$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29057DmO(InterfaceC09350Kg interfaceC09350Kg, Object obj, int i) {
        super(3, interfaceC09350Kg);
        this.f1477$t = i;
        this.A03 = obj;
    }

    public static BRC A00(C29057DmO c29057DmO) {
        return (BRC) ((C23108AxF) c29057DmO.A03).A05.getValue();
    }

    public static C0BC A01(Object obj, InterfaceC17500kW interfaceC17500kW, InterfaceC17500kW interfaceC17500kW2, int i) {
        return C0BB.A01(new C29057DmO((InterfaceC09350Kg) null, obj, i), interfaceC17500kW, interfaceC17500kW2);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:40:0x0004. Please report as an issue. */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4;
        int i;
        Object obj5;
        int i2;
        C29057DmO c29057DmO;
        Object obj6;
        Object obj7;
        int i3;
        InterfaceC09350Kg interfaceC09350Kg = (InterfaceC09350Kg) obj3;
        switch (this.f1477$t) {
            case 0:
                obj4 = this.A03;
                i = 0;
                c29057DmO = new C29057DmO(interfaceC09350Kg, obj4, i);
                c29057DmO.A01 = obj;
                c29057DmO.A02 = obj2;
                break;
            case 1:
                obj4 = this.A03;
                i = 1;
                c29057DmO = new C29057DmO(interfaceC09350Kg, obj4, i);
                c29057DmO.A01 = obj;
                c29057DmO.A02 = obj2;
                break;
            case 2:
                obj4 = this.A03;
                i = 2;
                c29057DmO = new C29057DmO(interfaceC09350Kg, obj4, i);
                c29057DmO.A01 = obj;
                c29057DmO.A02 = obj2;
                break;
            case 3:
                obj4 = this.A03;
                i = 3;
                c29057DmO = new C29057DmO(interfaceC09350Kg, obj4, i);
                c29057DmO.A01 = obj;
                c29057DmO.A02 = obj2;
                break;
            case 4:
                obj4 = this.A03;
                i = 4;
                c29057DmO = new C29057DmO(interfaceC09350Kg, obj4, i);
                c29057DmO.A01 = obj;
                c29057DmO.A02 = obj2;
                break;
            case 5:
                obj5 = this.A01;
                i2 = 5;
                c29057DmO = new C29057DmO(obj5, interfaceC09350Kg, i2);
                c29057DmO.A02 = obj;
                c29057DmO.A03 = obj2;
                break;
            case 6:
                obj4 = this.A03;
                i = 6;
                c29057DmO = new C29057DmO(interfaceC09350Kg, obj4, i);
                c29057DmO.A01 = obj;
                c29057DmO.A02 = obj2;
                break;
            case 7:
                obj4 = this.A03;
                i = 7;
                c29057DmO = new C29057DmO(interfaceC09350Kg, obj4, i);
                c29057DmO.A01 = obj;
                c29057DmO.A02 = obj2;
                break;
            case 8:
                obj4 = this.A03;
                i = 8;
                c29057DmO = new C29057DmO(interfaceC09350Kg, obj4, i);
                c29057DmO.A01 = obj;
                c29057DmO.A02 = obj2;
                break;
            case 9:
                obj4 = this.A03;
                i = 9;
                c29057DmO = new C29057DmO(interfaceC09350Kg, obj4, i);
                c29057DmO.A01 = obj;
                c29057DmO.A02 = obj2;
                break;
            case 10:
                obj4 = this.A03;
                i = 10;
                c29057DmO = new C29057DmO(interfaceC09350Kg, obj4, i);
                c29057DmO.A01 = obj;
                c29057DmO.A02 = obj2;
                break;
            case 11:
                obj4 = this.A03;
                i = 11;
                c29057DmO = new C29057DmO(interfaceC09350Kg, obj4, i);
                c29057DmO.A01 = obj;
                c29057DmO.A02 = obj2;
                break;
            case 12:
                c29057DmO = new C29057DmO(this.A03, this.A01, interfaceC09350Kg, 12);
                c29057DmO.A02 = obj2;
                break;
            case 13:
                obj4 = this.A03;
                i = 13;
                c29057DmO = new C29057DmO(interfaceC09350Kg, obj4, i);
                c29057DmO.A01 = obj;
                c29057DmO.A02 = obj2;
                break;
            case 14:
                obj4 = this.A03;
                i = 14;
                c29057DmO = new C29057DmO(interfaceC09350Kg, obj4, i);
                c29057DmO.A01 = obj;
                c29057DmO.A02 = obj2;
                break;
            case 15:
                obj4 = this.A03;
                i = 15;
                c29057DmO = new C29057DmO(interfaceC09350Kg, obj4, i);
                c29057DmO.A01 = obj;
                c29057DmO.A02 = obj2;
                break;
            case 16:
                obj5 = this.A01;
                i2 = 16;
                c29057DmO = new C29057DmO(obj5, interfaceC09350Kg, i2);
                c29057DmO.A02 = obj;
                c29057DmO.A03 = obj2;
                break;
            case 17:
                obj4 = this.A03;
                i = 17;
                c29057DmO = new C29057DmO(interfaceC09350Kg, obj4, i);
                c29057DmO.A01 = obj;
                c29057DmO.A02 = obj2;
                break;
            case 18:
                obj5 = this.A01;
                i2 = 18;
                c29057DmO = new C29057DmO(obj5, interfaceC09350Kg, i2);
                c29057DmO.A02 = obj;
                c29057DmO.A03 = obj2;
                break;
            case 19:
                obj4 = this.A03;
                i = 19;
                c29057DmO = new C29057DmO(interfaceC09350Kg, obj4, i);
                c29057DmO.A01 = obj;
                c29057DmO.A02 = obj2;
                break;
            case 20:
                obj4 = this.A03;
                i = 20;
                c29057DmO = new C29057DmO(interfaceC09350Kg, obj4, i);
                c29057DmO.A01 = obj;
                c29057DmO.A02 = obj2;
                break;
            case 21:
                obj6 = this.A01;
                obj7 = this.A03;
                i3 = 21;
                c29057DmO = new C29057DmO(obj7, obj6, interfaceC09350Kg, i3);
                c29057DmO.A02 = obj2;
                break;
            case 22:
                obj6 = this.A01;
                obj7 = this.A03;
                i3 = 22;
                c29057DmO = new C29057DmO(obj7, obj6, interfaceC09350Kg, i3);
                c29057DmO.A02 = obj2;
                break;
            case 23:
                obj6 = this.A01;
                obj7 = this.A03;
                i3 = 23;
                c29057DmO = new C29057DmO(obj7, obj6, interfaceC09350Kg, i3);
                c29057DmO.A02 = obj2;
                break;
            case 24:
                obj6 = this.A01;
                obj7 = this.A03;
                i3 = 24;
                c29057DmO = new C29057DmO(obj7, obj6, interfaceC09350Kg, i3);
                c29057DmO.A02 = obj2;
                break;
            case 25:
                obj5 = this.A01;
                i2 = 25;
                c29057DmO = new C29057DmO(obj5, interfaceC09350Kg, i2);
                c29057DmO.A02 = obj;
                c29057DmO.A03 = obj2;
                break;
            default:
                obj5 = this.A01;
                i2 = 26;
                c29057DmO = new C29057DmO(obj5, interfaceC09350Kg, i2);
                c29057DmO.A02 = obj;
                c29057DmO.A03 = obj2;
                break;
        }
        return c29057DmO.invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:934:0x096d, code lost:
    
        if (r0 != r1) goto L654;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1042:0x0ba3  */
    /* JADX WARN: Removed duplicated region for block: B:1095:0x0c74  */
    /* JADX WARN: Removed duplicated region for block: B:1097:0x0c80  */
    /* JADX WARN: Removed duplicated region for block: B:1101:0x0c8d A[PHI: r14
      0x0c8d: PHI (r14v7 java.lang.String) = (r14v6 java.lang.String), (r14v9 java.lang.String) binds: [B:1096:0x0c7e, B:1094:0x0c72] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:778:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:783:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:945:0x099e  */
    /* JADX WARN: Removed duplicated region for block: B:970:0x0a20  */
    /* JADX WARN: Type inference failed for: r1v127, types: [X.BRN, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v129 */
    /* JADX WARN: Type inference failed for: r1v183, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v194 */
    /* JADX WARN: Type inference failed for: r1v205 */
    /* JADX WARN: Type inference failed for: r1v206 */
    /* JADX WARN: Type inference failed for: r1v207 */
    /* JADX WARN: Type inference failed for: r1v208 */
    /* JADX WARN: Type inference failed for: r1v209 */
    /* JADX WARN: Type inference failed for: r1v210 */
    /* JADX WARN: Type inference failed for: r1v211 */
    /* JADX WARN: Type inference failed for: r1v212 */
    /* JADX WARN: Type inference failed for: r1v213 */
    /* JADX WARN: Type inference failed for: r1v214 */
    /* JADX WARN: Type inference failed for: r1v215 */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object obj3;
        BTS bts;
        BRG brg;
        List list;
        boolean z;
        D5Y d5y;
        Integer num;
        C27629Cyv c27629Cyv;
        CKO cko;
        Integer num2;
        Integer num3;
        C27636Cz3 c27636Cz3;
        String str;
        CIZ ciz;
        String str2;
        String str3;
        String str4;
        Object obj4;
        C27629Cyv c27629Cyv2;
        boolean z2;
        Object objEmit;
        Object objA0t;
        int i;
        int iIntValue;
        String str5;
        String str6;
        ArrayList arrayListA0t;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        int iIntValue5;
        Locale locale;
        Object[] objArrCopyOf;
        String str7;
        Object next;
        Object next2;
        Object next3;
        UserFlowLogger userFlowLogger;
        long j;
        String str8;
        InterfaceC17470kT interfaceC17470kT;
        C23897BQa c23897BQa;
        C0AY c0ay;
        boolean z3;
        C21n c21n;
        boolean z4;
        EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData;
        C53072Yi c53072Yi;
        CSU csu;
        String str9;
        InterfaceC17470kT interfaceC17470kT2;
        Object obj5;
        C0AY c0ay2;
        C27203CqY c27203CqY;
        InterfaceC17500kW c28955DjV;
        C39274Il3 c39274Il3;
        C25860CHg c25860CHg;
        BTO bto;
        C25860CHg c25860CHg2;
        switch (this.f1477$t) {
            case 0:
                C0AY c0ay3 = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    InterfaceC17470kT interfaceC17470kT3 = (InterfaceC17470kT) this.A01;
                    List[] listArr = (List[]) ((Object[]) this.A02);
                    ArrayList arrayListA1T = AnonymousClass177.A1T(AbstractC061004r.A0D(new List[]{listArr[0], listArr[1]}));
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    Iterator it = arrayListA1T.iterator();
                    while (it.hasNext()) {
                        Object next4 = it.next();
                        if (hashSetA0x.add(((C22641Ap3) next4).A07)) {
                            arrayListA0t2.add(next4);
                        }
                    }
                    List listA00 = C22559Ane.A00(arrayListA0t2, 0);
                    this.A00 = 1;
                    objEmit = interfaceC17470kT3.emit(listA00, this);
                    objA0t = c0ay3;
                    break;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 1:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                objA0t = (BRN) this.A01;
                List list2 = (List) this.A02;
                List list3 = objA0t.A03;
                C23099Ax6 c23099Ax6 = (C23099Ax6) this.A03;
                Iterator it2 = list3.iterator();
                int i2 = 0;
                while (true) {
                    if (it2.hasNext()) {
                        if (!C24750yX.areEqual(((BSV) ((BTS) it2.next()).A01).A03, c23099Ax6.A05)) {
                            i2++;
                        } else if (i2 != -1) {
                            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                            for (Object obj6 : list2) {
                                if (!((List) ((BTS) objA0t.A03.get(i2)).A00).contains(obj6)) {
                                    arrayListA0t3.add(obj6);
                                }
                            }
                            BTS bts2 = (BTS) objA0t.A03.get(i2);
                            bts2.A00 = AbstractC12100Xa.A0e(arrayListA0t3, (Collection) bts2.A00);
                            return objA0t;
                        }
                    }
                }
                return objA0t;
            case 2:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C22606AoP c22606AoP = (C22606AoP) this.A01;
                C23956BSt c23956BSt = (C23956BSt) this.A02;
                BQV bqv = (BQV) ((C23143Axu) this.A03).A0D.getValue();
                C28552Dcg c28552Dcg = bqv.A04;
                CQB cqb = c22606AoP.A08;
                boolean z5 = cqb instanceof C25869CHp;
                boolean z6 = cqb instanceof C25865CHl;
                E70 e70 = c22606AoP.A0A;
                C28552Dcg c28552Dcg2 = e70 instanceof C28552Dcg ? (C28552Dcg) e70 : null;
                if (z6) {
                    c28552Dcg = null;
                } else if (z5 || c28552Dcg2 != null) {
                    c28552Dcg = c28552Dcg2;
                }
                boolean z7 = C24750yX.areEqual(cqb, C25867CHn.A00) || (C23143Axu.A00((C23143Axu) this.A03).A0e && D1J.A01(c22606AoP.A08) && !c22606AoP.A0S);
                C34801ek c34801ek = (C34801ek) C272118f.A01(66034);
                C23924BRb c23924BRbA00 = C23143Axu.A00((C23143Axu) this.A03);
                if (!c23924BRbA00.A0e) {
                    z = c23924BRbA00.A0f;
                }
                C23143Axu c23143Axu = (C23143Axu) this.A03;
                C23924BRb c23924BRbA002 = C23143Axu.A00(c23143Axu);
                if (c23143Axu.A08.A0o()) {
                    FbUserSession fbUserSession = c23143Axu.A03;
                    boolean z8 = c23924BRbA002.A0e;
                    String str10 = c23924BRbA002.A0D;
                    Collection<BTO> collectionValues = c23924BRbA002.A0U.values();
                    ArrayList arrayListA1R = AnonymousClass177.A1R(collectionValues);
                    for (BTO bto2 : collectionValues) {
                        String str11 = bto2.A02;
                        String str12 = bto2.A01;
                        C24750yX.A0H(str11, 1, str12);
                        C26216CYx c26216CYx = new C26216CYx();
                        c26216CYx.A00 = str11;
                        c26216CYx.A01 = str12;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA1R.add(c26216CYx);
                    }
                    C24750yX.A0G(fbUserSession, 0);
                    C34801ek c34801ek2 = (C34801ek) C272118f.A01(66034);
                    boolean zA1X = C18N.A1X(C1CO.A08(), 36321052387984616L);
                    boolean zA03 = c34801ek2.A03(fbUserSession);
                    boolean zA05 = c34801ek2.A05(fbUserSession, str10);
                    C27623Cyo c27623Cyo = new C27623Cyo();
                    c27623Cyo.A00 = zA05;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    d5y = new D5Y(c27623Cyo, arrayListA1R, 28, z8, zA1X, zA03);
                } else {
                    d5y = new D5Y(null, null, 255, false, false, false);
                }
                C23143Axu c23143Axu2 = (C23143Axu) this.A03;
                C23924BRb c23924BRbA003 = C23143Axu.A00(c23143Axu2);
                C27636Cz3 c27636Cz32 = bqv.A03;
                String str13 = null;
                if (c27636Cz32 != null && (c27629Cyv2 = c27636Cz32.A00) != null && c27629Cyv2.A00 == C0RG.A00) {
                    str13 = c27629Cyv2.A01;
                }
                if (c23143Axu2.A08.A0o()) {
                    ThreadKey threadKey = c23924BRbA003.A0B;
                    String strA0g = C18O.A0g(threadKey);
                    FbUserSession fbUserSession2 = c23143Axu2.A03;
                    Integer num4 = threadKey.A13() ? C0RG.A00 : c23924BRbA003.A0Y ? C0RG.A0C : C0RG.A01;
                    String str14 = c23924BRbA003.A0E;
                    Uri uri = c23924BRbA003.A02;
                    String strValueOf = String.valueOf(uri);
                    String strValueOf2 = String.valueOf(uri);
                    String strValueOf3 = String.valueOf(c23924BRbA003.A04);
                    Map map = c23924BRbA003.A0U;
                    LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(C03S.A00(map.size()));
                    Iterator itA12 = AnonymousClass001.A12(map);
                    while (itA12.hasNext()) {
                        Map.Entry entry = (Map.Entry) itA12.next();
                        linkedHashMapA0s.put(entry.getKey(), ((BTO) entry.getValue()).A00.toString());
                    }
                    String str15 = c23924BRbA003.A0D;
                    String str16 = c22606AoP.A0H;
                    C24750yX.A0J(fbUserSession2, num4);
                    CQB cqb2 = c22606AoP.A08;
                    VisualCanvas visualCanvas = c22606AoP.A02;
                    C28552Dcg c28552Dcg3 = c28552Dcg;
                    boolean z9 = cqb2 instanceof C25869CHp;
                    boolean z10 = cqb2 instanceof C25865CHl;
                    E70 e702 = c22606AoP.A0A;
                    C28552Dcg c28552Dcg4 = e702 instanceof C28552Dcg ? (C28552Dcg) e702 : null;
                    if (z10) {
                        c28552Dcg3 = null;
                    } else if (z9 || c28552Dcg4 != null) {
                        c28552Dcg3 = c28552Dcg4;
                    }
                    Integer numA0e = null;
                    String str17 = c28552Dcg3 != null ? c28552Dcg3.A00 : null;
                    if (cqb2 instanceof C25867CHn) {
                        num = C0RG.A00;
                    } else if (cqb2 instanceof C25866CHm) {
                        num = C0RG.A01;
                    } else if (cqb2 instanceof C25868CHo) {
                        num = C0RG.A0C;
                    } else if (cqb2 instanceof C25870CHq) {
                        num = C0RG.A0N;
                    } else if (z9) {
                        num = C0RG.A0Y;
                    } else if (z10) {
                        num = C0RG.A0j;
                    } else {
                        if (!(cqb2 instanceof C25864CHk)) {
                            throw C18N.A16();
                        }
                        num = C0RG.A0u;
                    }
                    Integer num5 = C0RG.A00;
                    if (num4 == num5) {
                        c27629Cyv = null;
                        if (visualCanvas != null) {
                            str2 = visualCanvas.backgroundVideoUrl;
                            str3 = visualCanvas.backgroundImageUrl;
                        } else {
                            str2 = null;
                            str3 = null;
                        }
                        if (strValueOf3 != null && !c22606AoP.A0S) {
                            c27629Cyv = new C27629Cyv(strValueOf3, num5);
                        } else if (str2 != null) {
                            c27629Cyv = new C27629Cyv(str2, C0RG.A01);
                        } else if (str3 != null) {
                            c27629Cyv = new C27629Cyv(str3, num5);
                        } else if (strValueOf != null) {
                            c27629Cyv = new C27629Cyv(strValueOf, num5);
                        } else if (str14 != null) {
                            c27629Cyv = new C27629Cyv(str14, num5);
                        }
                    } else if (((C34801ek) C272118f.A01(66034)).A05(fbUserSession2, str15)) {
                        c27629Cyv = null;
                    } else {
                        String str18 = c22606AoP.A0H;
                        String str19 = strValueOf3;
                        String str20 = str17;
                        if (num4 != C0RG.A0C) {
                            str20 = (String) linkedHashMapA0s.get(str18);
                            if (str20 == null) {
                                str19 = str20;
                            } else if (strValueOf3 == null) {
                                str19 = str13;
                                c27629Cyv = null;
                                if (str13 != null) {
                                }
                            }
                            c27629Cyv = new C27629Cyv(str19, num5);
                        } else if (str17 == null || str17.length() == 0) {
                            if (str13 != null && str13.length() != 0 && !str13.equals(strValueOf3)) {
                                if (str17 == null) {
                                    str20 = str13;
                                }
                                if (str20 != null) {
                                }
                            }
                            str20 = (String) linkedHashMapA0s.get(str18);
                            if (str20 == null) {
                            }
                            c27629Cyv = new C27629Cyv(str19, num5);
                        } else if (str20 != null) {
                        }
                    }
                    if (strValueOf2 != null) {
                        boolean z11 = strValueOf != null;
                        C27629Cyv c27629Cyv3 = null;
                        if (strValueOf3 == null && str17 == null && z11 && strValueOf2 != null) {
                            c27629Cyv3 = new C27629Cyv(strValueOf2, num5);
                        }
                        C27629Cyv c27629Cyv4 = str17 != null ? new C27629Cyv(str17, num5) : null;
                        if (visualCanvas == null || (ciz = visualCanvas.avatarAnimation) == null) {
                            cko = null;
                            if (visualCanvas == null) {
                                num2 = null;
                                num3 = null;
                            }
                            C24750yX.A0G(num, 2);
                            c27636Cz3 = new C27636Cz3();
                            c27636Cz3.A09 = strA0g;
                            c27636Cz3.A07 = num;
                            c27636Cz3.A00 = c27629Cyv;
                            c27636Cz3.A01 = c27629Cyv3;
                            c27636Cz3.A02 = c27629Cyv4;
                            c27636Cz3.A03 = cko;
                            c27636Cz3.A04 = num2;
                            c27636Cz3.A06 = num3;
                            c27636Cz3.A05 = numA0e;
                            c27636Cz3.A08 = str16;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        } else {
                            int iOrdinal = ciz.ordinal();
                            if (iOrdinal == 0) {
                                cko = CKO.A07;
                            } else {
                                if (iOrdinal != 1) {
                                    throw C18N.A16();
                                }
                                cko = CKO.A08;
                            }
                        }
                        num2 = visualCanvas.currentChapterIndex;
                        num3 = visualCanvas.totalChapters;
                        CurrentFacts currentFacts = visualCanvas.currentFacts;
                        if (currentFacts != null && (str = currentFacts.score) != null) {
                            numA0e = AbstractC18180ln.A0e(str);
                        }
                        C24750yX.A0G(num, 2);
                        c27636Cz3 = new C27636Cz3();
                        c27636Cz3.A09 = strA0g;
                        c27636Cz3.A07 = num;
                        c27636Cz3.A00 = c27629Cyv;
                        c27636Cz3.A01 = c27629Cyv3;
                        c27636Cz3.A02 = c27629Cyv4;
                        c27636Cz3.A03 = cko;
                        c27636Cz3.A04 = num2;
                        c27636Cz3.A06 = num3;
                        c27636Cz3.A05 = numA0e;
                        c27636Cz3.A08 = str16;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                } else {
                    c27636Cz3 = null;
                }
                boolean zA15 = (c23956BSt == null || c23956BSt.A05 || c23956BSt.A04 != null || (str4 = c23956BSt.A02) == null || str4.length() == 0 || (obj4 = c23956BSt.A00) == null) ? false : AbstractC12100Xa.A15(AbstractC23750vr.A07(EnumC25995CMp.IN_REVIEW, EnumC25995CMp.REJECTED, EnumC25995CMp.SAFETY_WARNING, EnumC25995CMp.TAKEN_DOWN), obj4);
                C23143Axu c23143Axu3 = (C23143Axu) this.A03;
                boolean z12 = c23143Axu3.A07.A00() && !C23143Axu.A00(c23143Axu3).A0U.isEmpty() && (C23143Axu.A00((C23143Axu) this.A03).A00 <= 1 || !c34801ek.A03(((C23143Axu) this.A03).A03));
                C23924BRb c23924BRb = bqv.A01;
                C24750yX.A0G(c23924BRb, 0);
                BQV bqv2 = new BQV();
                bqv2.A01 = c23924BRb;
                bqv2.A05 = c22606AoP;
                bqv2.A02 = d5y;
                bqv2.A03 = c27636Cz3;
                bqv2.A07 = z;
                bqv2.A04 = c28552Dcg;
                bqv2.A09 = zA15;
                bqv2.A00 = c23956BSt;
                bqv2.A08 = z12;
                bqv2.A06 = z7;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return bqv2;
            case 3:
                C0AY c0ay4 = C0AY.A02;
                i = 1;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    InterfaceC17470kT interfaceC17470kT4 = (InterfaceC17470kT) this.A01;
                    DAI dai = DAI.A00;
                    C03R c03rA03 = dai.A03((EnumC25998CMs) ((C23108AxF) this.A03).A08.getValue(), C0RG.A01);
                    C03R c03rA032 = dai.A03((EnumC25998CMs) ((C23108AxF) this.A03).A08.getValue(), C0RG.A00);
                    BRC brcA00 = A00(this);
                    int i3 = brcA00 != null ? brcA00.A02 : 0;
                    BRC brcA002 = A00(this);
                    int i4 = brcA002 != null ? brcA002.A01 : 0;
                    BRC brcA003 = A00(this);
                    int i5 = brcA003 != null ? brcA003.A00 : 0;
                    Context contextA08 = AbstractC22353AkE.A08(((C23108AxF) this.A03).A00);
                    BRC brcA004 = A00(this);
                    Integer numA0k = brcA004 != null ? AbstractC22352AkD.A0k(brcA004.A02) : null;
                    BRC brc = (BRC) ((C23108AxF) this.A03).A06.getValue();
                    Integer numA0k2 = brc != null ? AbstractC22352AkD.A0k(brc.A02) : null;
                    if (numA0k2 == null || (iIntValue4 = numA0k2.intValue()) <= 0) {
                        if (numA0k != null && (iIntValue = numA0k.intValue()) > 0) {
                            str5 = String.format(Locale.getDefault(), C18N.A0t(contextA08, 2132018378), Arrays.copyOf(new Object[]{DAI.A02(contextA08, iIntValue)}, 1));
                            C24750yX.A0C(str5);
                        }
                        str5 = "+0%";
                    } else {
                        if (numA0k != null && (iIntValue5 = numA0k.intValue()) >= 0) {
                            float fRound = Math.round((((iIntValue5 - iIntValue4) / iIntValue4) * 100.0f) * 10.0f) / 10.0f;
                            if (fRound > 0.0f) {
                                locale = Locale.getDefault();
                                objArrCopyOf = Arrays.copyOf(new Object[]{Float.valueOf(fRound)}, 1);
                                str7 = "+%.1f%%";
                            } else if (fRound < 0.0f) {
                                locale = Locale.getDefault();
                                objArrCopyOf = Arrays.copyOf(new Object[]{Float.valueOf(fRound)}, 1);
                                str7 = "%.1f%%";
                            }
                            str5 = String.format(locale, str7, objArrCopyOf);
                            C24750yX.A0C(str5);
                        }
                        str5 = "+0%";
                    }
                    BRC brcA005 = A00(this);
                    Integer numA0k3 = brcA005 != null ? AbstractC22352AkD.A0k(brcA005.A03) : null;
                    BRC brc2 = (BRC) ((C23108AxF) this.A03).A06.getValue();
                    Integer numA0k4 = brc2 != null ? AbstractC22352AkD.A0k(brc2.A03) : null;
                    int i6 = 0;
                    if (numA0k4 != null && (iIntValue2 = numA0k4.intValue()) > 0 && numA0k3 != null && (iIntValue3 = numA0k3.intValue()) >= 0) {
                        i6 = (int) (((iIntValue3 - iIntValue2) / iIntValue2) * 100.0f);
                    }
                    String strA01 = DAI.A01(AbstractC22357AkI.A04(c03rA03));
                    String strA012 = DAI.A01(AbstractC22356AkH.A04(c03rA03));
                    int iA04 = AbstractC22357AkI.A04(c03rA032);
                    int iA042 = AbstractC22356AkH.A04(c03rA032);
                    BRC brcA006 = A00(this);
                    if (brcA006 == null || (str6 = brcA006.A04) == null) {
                        str6 = "";
                    }
                    BRC brcA007 = A00(this);
                    if (brcA007 == null || (arrayListA0t = brcA007.A05) == null) {
                        arrayListA0t = AnonymousClass001.A0t();
                    }
                    boolean zA1a = AbstractC22359AkK.A1a(((C23108AxF) this.A03).A07);
                    C23897BQa c23897BQa2 = new C23897BQa();
                    c23897BQa2.A04 = i3;
                    c23897BQa2.A03 = i4;
                    c23897BQa2.A00 = i5;
                    c23897BQa2.A07 = str5;
                    c23897BQa2.A05 = i6;
                    c23897BQa2.A09 = strA01;
                    c23897BQa2.A08 = strA012;
                    c23897BQa2.A02 = iA04;
                    c23897BQa2.A01 = iA042;
                    c23897BQa2.A06 = str6;
                    c23897BQa2.A0A = arrayListA0t;
                    c23897BQa2.A0B = zA1a;
                    c0ay = c0ay4;
                    c23897BQa = c23897BQa2;
                    interfaceC17470kT = interfaceC17470kT4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c0ay2 = c0ay;
                    obj5 = c23897BQa;
                    interfaceC17470kT2 = interfaceC17470kT;
                    this.A00 = i;
                    objEmit = interfaceC17470kT2.emit(obj5, this);
                    objA0t = c0ay2;
                    break;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 4:
                Object obj7 = C0AY.A02;
                objA0t = 0;
                objA0t = 0;
                try {
                    if (this.A00 != 0) {
                        C0AX.A01(obj);
                        return obj;
                    }
                    C0AX.A01(obj);
                    Object obj8 = this.A01;
                    List list4 = (List) this.A02;
                    Iterator it3 = list4.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            next = it3.next();
                            if (C24750yX.areEqual(((C22645Ap7) next).A0I, obj8)) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    C22645Ap7 c22645Ap7 = (C22645Ap7) next;
                    if (c22645Ap7 == null) {
                        AvatarCoinFlipRepository avatarCoinFlipRepository = (AvatarCoinFlipRepository) this.A03;
                        Iterator it4 = list4.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                next3 = it4.next();
                                String str21 = ((C22645Ap7) next3).A0I;
                                C273418w.A0G(avatarCoinFlipRepository.A04);
                                if (C24750yX.areEqual(str21, C27655CzQ.A00(DIO.A00))) {
                                }
                            } else {
                                next3 = null;
                            }
                        }
                        c22645Ap7 = (C22645Ap7) next3;
                    }
                    AvatarCoinFlipRepository avatarCoinFlipRepository2 = (AvatarCoinFlipRepository) this.A03;
                    Iterator it5 = list4.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            next2 = it5.next();
                            String str22 = ((C22645Ap7) next2).A0I;
                            C273418w.A0G(avatarCoinFlipRepository2.A04);
                            if (C24750yX.areEqual(str22, C27655CzQ.A00(DIN.A00))) {
                            }
                        } else {
                            next2 = null;
                        }
                    }
                    C22645Ap7 c22645Ap72 = (C22645Ap7) next2;
                    if (c22645Ap7 != null && c22645Ap72 != null) {
                        C23952BSp c23952BSp = new C23952BSp(c22645Ap7, c22645Ap72);
                        C273418w.A0G(((AvatarCoinFlipRepository) this.A03).A03);
                        Object obj9 = c23952BSp;
                        if (C18N.A1X(C1CO.A0B(((AvatarCoinFlipRepository) this.A03).A00, 0), 36324471157773922L)) {
                            AvatarCoinFlipAssetsDownloader avatarCoinFlipAssetsDownloader = (AvatarCoinFlipAssetsDownloader) ((AvatarCoinFlipRepository) this.A03).A05.getValue();
                            this.A01 = null;
                            this.A00 = 1;
                            Object objA02 = avatarCoinFlipAssetsDownloader.A02(c23952BSp, this);
                            obj9 = objA02;
                            if (objA02 == obj7) {
                                return obj7;
                            }
                        }
                        return obj9;
                    }
                    return objA0t;
                } catch (COy e) {
                    AbstractC19000nL.A05("AvatarCoinFlipRepository", e, "Failed to obtain local assets for coin flip model");
                    return null;
                }
            case 5:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C27583Cy1 c27583Cy1 = (C27583Cy1) this.A02;
                Object obj10 = this.A03;
                if (((UserFlowLogger) this.A01).isOngoingFlow(c27583Cy1.A00)) {
                    if (C24750yX.areEqual(obj10, C23221AzF.A00)) {
                        userFlowLogger = (UserFlowLogger) this.A01;
                        j = c27583Cy1.A00;
                        str8 = "no_end_marker";
                    } else if (obj10 instanceof C23219AzD) {
                        ((UserFlowLogger) this.A01).flowEndCancel(c27583Cy1.A00, CancelReason.SYSTEM_CANCELLED);
                    } else {
                        if (!(obj10 instanceof C23220AzE)) {
                            throw C18N.A16();
                        }
                        userFlowLogger = (UserFlowLogger) this.A01;
                        j = c27583Cy1.A00;
                        str8 = "unexpected_failure";
                    }
                    userFlowLogger.flowEndFail(j, str8, null);
                }
                return C0Es.A00;
            case 6:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                ((C25714C6l) this.A03).A1e((C194979Hm) this.A01, (C23901BQe) this.A02);
                return C0Es.A00;
            case 7:
                C0AY c0ay5 = C0AY.A02;
                i = 1;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    InterfaceC17470kT interfaceC17470kT5 = (InterfaceC17470kT) this.A01;
                    Object[] objArr = (Object[]) this.A02;
                    Object obj11 = objArr[0];
                    C24750yX.A0K(obj11, "null cannot be cast to non-null type com.facebook.messaging.encryptedbackups.nux.repository.EncryptedBackupStatusRepository.LoadableStatus<com.encryptedbackups.statemanager.model.BackupState>");
                    C23942BRt c23942BRt = (C23942BRt) objArr[2];
                    Object obj12 = objArr[3];
                    C24750yX.A0K(obj12, "null cannot be cast to non-null type com.facebook.messaging.encryptedbackups.nux.repository.EncryptedBackupVdStatusRepository.VdStatusResult");
                    CPT cpt = (CPT) obj12;
                    Object obj13 = objArr[4];
                    String strA00 = C18M.A00(1);
                    C24750yX.A0K(obj13, strA00);
                    boolean zA1U = AnonymousClass001.A1U(obj13);
                    Object obj14 = objArr[5];
                    C24750yX.A0K(obj14, strA00);
                    boolean zA1U2 = AnonymousClass001.A1U(obj14);
                    Object objBeV = ((InterfaceC89114Dn) obj11).BeV();
                    CPS cps = c23942BRt != null ? c23942BRt.A01 : null;
                    CPS cps2 = c23942BRt != null ? c23942BRt.A00 : null;
                    AbstractC26035CPe abstractC26035CPe = (AbstractC26035CPe) ((EncryptedBackupsSettingFragmentViewData) this.A03).A0S.getValue();
                    if (abstractC26035CPe instanceof C41) {
                        z3 = true;
                        if (!(((C41) abstractC26035CPe).A00 instanceof C26026COb)) {
                        }
                        boolean zA02 = EncryptedBackupsSettingFragmentViewData.A02(CLS.A08, cpt);
                        EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData2 = (EncryptedBackupsSettingFragmentViewData) this.A03;
                        c21n = C21n.A04;
                        boolean zA1W = C18O.A1W(objBeV, c21n);
                        if (objBeV != c21n) {
                            z4 = false;
                            if (objBeV == C21n.A03) {
                            }
                            boolean zA032 = EncryptedBackupsSettingFragmentViewData.A03(cpt, encryptedBackupsSettingFragmentViewData2);
                            InterfaceC90164Io interfaceC90164IoA0b = AbstractC22361AkM.A0b(((EncryptedBackupsSettingFragmentViewData) this.A03).A08);
                            C1DO c1doA03 = AbstractC62132rj.A03();
                            boolean zA1V = C18N.A1V(c1doA03, interfaceC90164IoA0b, 36315726608869374L);
                            boolean zA1N = AnonymousClass001.A1N(C18N.A1V(c1doA03, AbstractC22361AkM.A0b(((EncryptedBackupsSettingFragmentViewData) this.A03).A08), 36315726614439970L) ? 1 : 0);
                            boolean zA1N2 = AnonymousClass001.A1N(AbstractC22357AkI.A0V(((EncryptedBackupsSettingFragmentViewData) this.A03).A08).A0F() ? 1 : 0);
                            CLS cls = CLS.A06;
                            boolean zA022 = EncryptedBackupsSettingFragmentViewData.A02(cls, cpt);
                            encryptedBackupsSettingFragmentViewData = (EncryptedBackupsSettingFragmentViewData) this.A03;
                            c53072Yi = null;
                            if (AbstractC22357AkI.A0V(encryptedBackupsSettingFragmentViewData.A08).A0F() && EncryptedBackupsSettingFragmentViewData.A02(cls, cpt) && (csu = AbstractC22357AkI.A0U(encryptedBackupsSettingFragmentViewData.A0J).A00) != null && (str9 = csu.A00) != null) {
                                c53072Yi = new C53072Yi(str9);
                            }
                            boolean zA023 = EncryptedBackupsSettingFragmentViewData.A02(CLS.A0F, cpt);
                            boolean zA01 = ((C22L) C273418w.A0D(((EncryptedBackupsSettingFragmentViewData) this.A03).A09)).A01();
                            EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData3 = (EncryptedBackupsSettingFragmentViewData) this.A03;
                            C273418w.A0G(encryptedBackupsSettingFragmentViewData3.A09);
                            boolean zA1X2 = C18N.A1X(C1CO.A0B(encryptedBackupsSettingFragmentViewData3.A01, 0), 36320661522039442L);
                            boolean zA033 = ((C22L) C273418w.A0D(((EncryptedBackupsSettingFragmentViewData) this.A03).A09)).A03(false);
                            boolean zA1V2 = C18N.A1V(c1doA03, AbstractC22361AkM.A0b(((EncryptedBackupsSettingFragmentViewData) this.A03).A08), 36315726615685162L);
                            C273418w.A0G(((EncryptedBackupsSettingFragmentViewData) this.A03).A07);
                            boolean zA024 = EncryptedBackupsSettingFragmentViewData.A02(CLS.A0H, cpt);
                            boolean zA1X3 = C18N.A1X(((C1XH) C273418w.A0D(((EncryptedBackupsSettingFragmentViewData) this.A03).A0D)).A00, 36315726624598127L);
                            boolean zA1V3 = C18N.A1V(c1doA03, AbstractC22361AkM.A0b(((EncryptedBackupsSettingFragmentViewData) this.A03).A08), 36315726623877223L);
                            boolean z13 = AbstractC22362AkN.A0i(((EncryptedBackupsSettingFragmentViewData) this.A03).A04).A03;
                            int iA01 = ((EbIrbBackupProgressApi) C273418w.A0D(((EncryptedBackupsSettingFragmentViewData) this.A03).A04)).A01();
                            boolean zA1V4 = C18N.A1V(c1doA03, AbstractC22361AkM.A0b(((EncryptedBackupsSettingFragmentViewData) this.A03).A08), 2342158735840192645L);
                            C23901BQe c23901BQe = new C23901BQe();
                            c23901BQe.A02 = cps;
                            c23901BQe.A01 = cps2;
                            c23901BQe.A04 = z3;
                            c23901BQe.A07 = zA02;
                            c23901BQe.A0B = zA1W;
                            c23901BQe.A0C = z4;
                            c23901BQe.A0F = zA032;
                            c23901BQe.A0O = zA1V;
                            c23901BQe.A0I = zA1N;
                            c23901BQe.A0D = zA1N2;
                            c23901BQe.A05 = zA022;
                            c23901BQe.A03 = c53072Yi;
                            c23901BQe.A06 = zA023;
                            c23901BQe.A0K = zA01;
                            c23901BQe.A0L = zA1U;
                            c23901BQe.A0E = zA1X2;
                            c23901BQe.A0J = zA033;
                            c23901BQe.A0A = zA1V2;
                            c23901BQe.A08 = zA024;
                            c23901BQe.A0M = zA1X3;
                            c23901BQe.A0N = zA1U2;
                            c23901BQe.A0H = zA1V3;
                            c23901BQe.A0G = z13;
                            c23901BQe.A00 = iA01;
                            c23901BQe.A09 = zA1V4;
                            c0ay = c0ay5;
                            c23897BQa = c23901BQe;
                            interfaceC17470kT = interfaceC17470kT5;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c0ay2 = c0ay;
                            obj5 = c23897BQa;
                            interfaceC17470kT2 = interfaceC17470kT;
                            this.A00 = i;
                            objEmit = interfaceC17470kT2.emit(obj5, this);
                            objA0t = c0ay2;
                            break;
                        }
                        z4 = true;
                        boolean zA0322 = EncryptedBackupsSettingFragmentViewData.A03(cpt, encryptedBackupsSettingFragmentViewData2);
                        InterfaceC90164Io interfaceC90164IoA0b2 = AbstractC22361AkM.A0b(((EncryptedBackupsSettingFragmentViewData) this.A03).A08);
                        C1DO c1doA032 = AbstractC62132rj.A03();
                        boolean zA1V5 = C18N.A1V(c1doA032, interfaceC90164IoA0b2, 36315726608869374L);
                        boolean zA1N3 = AnonymousClass001.A1N(C18N.A1V(c1doA032, AbstractC22361AkM.A0b(((EncryptedBackupsSettingFragmentViewData) this.A03).A08), 36315726614439970L) ? 1 : 0);
                        boolean zA1N22 = AnonymousClass001.A1N(AbstractC22357AkI.A0V(((EncryptedBackupsSettingFragmentViewData) this.A03).A08).A0F() ? 1 : 0);
                        CLS cls2 = CLS.A06;
                        boolean zA0222 = EncryptedBackupsSettingFragmentViewData.A02(cls2, cpt);
                        encryptedBackupsSettingFragmentViewData = (EncryptedBackupsSettingFragmentViewData) this.A03;
                        c53072Yi = null;
                        if (AbstractC22357AkI.A0V(encryptedBackupsSettingFragmentViewData.A08).A0F()) {
                            c53072Yi = new C53072Yi(str9);
                        }
                        boolean zA0232 = EncryptedBackupsSettingFragmentViewData.A02(CLS.A0F, cpt);
                        boolean zA012 = ((C22L) C273418w.A0D(((EncryptedBackupsSettingFragmentViewData) this.A03).A09)).A01();
                        EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData32 = (EncryptedBackupsSettingFragmentViewData) this.A03;
                        C273418w.A0G(encryptedBackupsSettingFragmentViewData32.A09);
                        boolean zA1X22 = C18N.A1X(C1CO.A0B(encryptedBackupsSettingFragmentViewData32.A01, 0), 36320661522039442L);
                        boolean zA0332 = ((C22L) C273418w.A0D(((EncryptedBackupsSettingFragmentViewData) this.A03).A09)).A03(false);
                        boolean zA1V22 = C18N.A1V(c1doA032, AbstractC22361AkM.A0b(((EncryptedBackupsSettingFragmentViewData) this.A03).A08), 36315726615685162L);
                        C273418w.A0G(((EncryptedBackupsSettingFragmentViewData) this.A03).A07);
                        boolean zA0242 = EncryptedBackupsSettingFragmentViewData.A02(CLS.A0H, cpt);
                        boolean zA1X32 = C18N.A1X(((C1XH) C273418w.A0D(((EncryptedBackupsSettingFragmentViewData) this.A03).A0D)).A00, 36315726624598127L);
                        boolean zA1V32 = C18N.A1V(c1doA032, AbstractC22361AkM.A0b(((EncryptedBackupsSettingFragmentViewData) this.A03).A08), 36315726623877223L);
                        boolean z132 = AbstractC22362AkN.A0i(((EncryptedBackupsSettingFragmentViewData) this.A03).A04).A03;
                        int iA012 = ((EbIrbBackupProgressApi) C273418w.A0D(((EncryptedBackupsSettingFragmentViewData) this.A03).A04)).A01();
                        boolean zA1V42 = C18N.A1V(c1doA032, AbstractC22361AkM.A0b(((EncryptedBackupsSettingFragmentViewData) this.A03).A08), 2342158735840192645L);
                        C23901BQe c23901BQe2 = new C23901BQe();
                        c23901BQe2.A02 = cps;
                        c23901BQe2.A01 = cps2;
                        c23901BQe2.A04 = z3;
                        c23901BQe2.A07 = zA02;
                        c23901BQe2.A0B = zA1W;
                        c23901BQe2.A0C = z4;
                        c23901BQe2.A0F = zA0322;
                        c23901BQe2.A0O = zA1V5;
                        c23901BQe2.A0I = zA1N3;
                        c23901BQe2.A0D = zA1N22;
                        c23901BQe2.A05 = zA0222;
                        c23901BQe2.A03 = c53072Yi;
                        c23901BQe2.A06 = zA0232;
                        c23901BQe2.A0K = zA012;
                        c23901BQe2.A0L = zA1U;
                        c23901BQe2.A0E = zA1X22;
                        c23901BQe2.A0J = zA0332;
                        c23901BQe2.A0A = zA1V22;
                        c23901BQe2.A08 = zA0242;
                        c23901BQe2.A0M = zA1X32;
                        c23901BQe2.A0N = zA1U2;
                        c23901BQe2.A0H = zA1V32;
                        c23901BQe2.A0G = z132;
                        c23901BQe2.A00 = iA012;
                        c23901BQe2.A09 = zA1V42;
                        c0ay = c0ay5;
                        c23897BQa = c23901BQe2;
                        interfaceC17470kT = interfaceC17470kT5;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c0ay2 = c0ay;
                        obj5 = c23897BQa;
                        interfaceC17470kT2 = interfaceC17470kT;
                        this.A00 = i;
                        objEmit = interfaceC17470kT2.emit(obj5, this);
                        objA0t = c0ay2;
                    }
                    z3 = false;
                    boolean zA025 = EncryptedBackupsSettingFragmentViewData.A02(CLS.A08, cpt);
                    EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData22 = (EncryptedBackupsSettingFragmentViewData) this.A03;
                    c21n = C21n.A04;
                    boolean zA1W2 = C18O.A1W(objBeV, c21n);
                    if (objBeV != c21n) {
                    }
                    z4 = true;
                    boolean zA03222 = EncryptedBackupsSettingFragmentViewData.A03(cpt, encryptedBackupsSettingFragmentViewData22);
                    InterfaceC90164Io interfaceC90164IoA0b22 = AbstractC22361AkM.A0b(((EncryptedBackupsSettingFragmentViewData) this.A03).A08);
                    C1DO c1doA0322 = AbstractC62132rj.A03();
                    boolean zA1V52 = C18N.A1V(c1doA0322, interfaceC90164IoA0b22, 36315726608869374L);
                    boolean zA1N32 = AnonymousClass001.A1N(C18N.A1V(c1doA0322, AbstractC22361AkM.A0b(((EncryptedBackupsSettingFragmentViewData) this.A03).A08), 36315726614439970L) ? 1 : 0);
                    boolean zA1N222 = AnonymousClass001.A1N(AbstractC22357AkI.A0V(((EncryptedBackupsSettingFragmentViewData) this.A03).A08).A0F() ? 1 : 0);
                    CLS cls22 = CLS.A06;
                    boolean zA02222 = EncryptedBackupsSettingFragmentViewData.A02(cls22, cpt);
                    encryptedBackupsSettingFragmentViewData = (EncryptedBackupsSettingFragmentViewData) this.A03;
                    c53072Yi = null;
                    if (AbstractC22357AkI.A0V(encryptedBackupsSettingFragmentViewData.A08).A0F()) {
                    }
                    boolean zA02322 = EncryptedBackupsSettingFragmentViewData.A02(CLS.A0F, cpt);
                    boolean zA0122 = ((C22L) C273418w.A0D(((EncryptedBackupsSettingFragmentViewData) this.A03).A09)).A01();
                    EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData322 = (EncryptedBackupsSettingFragmentViewData) this.A03;
                    C273418w.A0G(encryptedBackupsSettingFragmentViewData322.A09);
                    boolean zA1X222 = C18N.A1X(C1CO.A0B(encryptedBackupsSettingFragmentViewData322.A01, 0), 36320661522039442L);
                    boolean zA03322 = ((C22L) C273418w.A0D(((EncryptedBackupsSettingFragmentViewData) this.A03).A09)).A03(false);
                    boolean zA1V222 = C18N.A1V(c1doA0322, AbstractC22361AkM.A0b(((EncryptedBackupsSettingFragmentViewData) this.A03).A08), 36315726615685162L);
                    C273418w.A0G(((EncryptedBackupsSettingFragmentViewData) this.A03).A07);
                    boolean zA02422 = EncryptedBackupsSettingFragmentViewData.A02(CLS.A0H, cpt);
                    boolean zA1X322 = C18N.A1X(((C1XH) C273418w.A0D(((EncryptedBackupsSettingFragmentViewData) this.A03).A0D)).A00, 36315726624598127L);
                    boolean zA1V322 = C18N.A1V(c1doA0322, AbstractC22361AkM.A0b(((EncryptedBackupsSettingFragmentViewData) this.A03).A08), 36315726623877223L);
                    boolean z1322 = AbstractC22362AkN.A0i(((EncryptedBackupsSettingFragmentViewData) this.A03).A04).A03;
                    int iA0122 = ((EbIrbBackupProgressApi) C273418w.A0D(((EncryptedBackupsSettingFragmentViewData) this.A03).A04)).A01();
                    boolean zA1V422 = C18N.A1V(c1doA0322, AbstractC22361AkM.A0b(((EncryptedBackupsSettingFragmentViewData) this.A03).A08), 2342158735840192645L);
                    C23901BQe c23901BQe22 = new C23901BQe();
                    c23901BQe22.A02 = cps;
                    c23901BQe22.A01 = cps2;
                    c23901BQe22.A04 = z3;
                    c23901BQe22.A07 = zA025;
                    c23901BQe22.A0B = zA1W2;
                    c23901BQe22.A0C = z4;
                    c23901BQe22.A0F = zA03222;
                    c23901BQe22.A0O = zA1V52;
                    c23901BQe22.A0I = zA1N32;
                    c23901BQe22.A0D = zA1N222;
                    c23901BQe22.A05 = zA02222;
                    c23901BQe22.A03 = c53072Yi;
                    c23901BQe22.A06 = zA02322;
                    c23901BQe22.A0K = zA0122;
                    c23901BQe22.A0L = zA1U;
                    c23901BQe22.A0E = zA1X222;
                    c23901BQe22.A0J = zA03322;
                    c23901BQe22.A0A = zA1V222;
                    c23901BQe22.A08 = zA02422;
                    c23901BQe22.A0M = zA1X322;
                    c23901BQe22.A0N = zA1U2;
                    c23901BQe22.A0H = zA1V322;
                    c23901BQe22.A0G = z1322;
                    c23901BQe22.A00 = iA0122;
                    c23901BQe22.A09 = zA1V422;
                    c0ay = c0ay5;
                    c23897BQa = c23901BQe22;
                    interfaceC17470kT = interfaceC17470kT5;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c0ay2 = c0ay;
                    obj5 = c23897BQa;
                    interfaceC17470kT2 = interfaceC17470kT;
                    this.A00 = i;
                    objEmit = interfaceC17470kT2.emit(obj5, this);
                    objA0t = c0ay2;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 8:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                InterfaceC89114Dn interfaceC89114Dn = (InterfaceC89114Dn) this.A01;
                boolean zContains = ((EncryptedBackupsSettingFragmentViewData) this.A03).A0M.contains(this.A02);
                Object objBeV2 = interfaceC89114Dn.BeV();
                if (objBeV2 != C21n.A04) {
                    z2 = objBeV2 == C21n.A03;
                }
                return new C194979Hm(zContains, z2, 4);
            case 9:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                B4V.A01((BTN) this.A01, (BTN) this.A02, (B4V) this.A03);
                return C0Es.A00;
            case 10:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                AbstractC26039CPi abstractC26039CPi = (AbstractC26039CPi) this.A01;
                Set set = (Set) this.A02;
                if (set.isEmpty()) {
                    return abstractC26039CPi;
                }
                C24750yX.A0G(abstractC26039CPi, 0);
                boolean z14 = abstractC26039CPi instanceof C4U;
                if (!z14) {
                    obj2 = null;
                    if (abstractC26039CPi instanceof C4V) {
                        obj3 = ((C4V) abstractC26039CPi).A00;
                    } else {
                        if (!(abstractC26039CPi instanceof C4W)) {
                            throw C18N.A16();
                        }
                        obj3 = ((C4W) abstractC26039CPi).A00;
                    }
                    bts = (BTS) obj3;
                    if (bts != null) {
                    }
                    brg = (BRG) obj2;
                    if (brg == null && (list = brg.A06) != null) {
                        if ((list instanceof Collection) && list.isEmpty()) {
                            return null;
                        }
                        Iterator it6 = list.iterator();
                        while (it6.hasNext()) {
                            List list5 = (List) ((BTM) it6.next()).A00;
                            if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                                Iterator it7 = list5.iterator();
                                while (it7.hasNext()) {
                                    if (set.contains(((BT0) it7.next()).A00)) {
                                        C29965E3g c29965E3gA00 = C29965E3g.A00(set, 46);
                                        if (z14) {
                                            BTS bts3 = (BTS) ((C4U) abstractC26039CPi).A00;
                                            C24750yX.A0G(bts3, 0);
                                            return new C4U(new BTS(23, c29965E3gA00.invoke(bts3.A00), bts3.A01));
                                        }
                                        if (abstractC26039CPi instanceof C4V) {
                                            C4V c4v = (C4V) abstractC26039CPi;
                                            Throwable th = c4v.A01;
                                            BTS bts4 = (BTS) c4v.A00;
                                            return new C4V(bts4 != null ? new BTS(23, c29965E3gA00.invoke(bts4.A00), bts4.A01) : null, th);
                                        }
                                        if (!(abstractC26039CPi instanceof C4W)) {
                                            throw C18N.A16();
                                        }
                                        BTS bts5 = (BTS) ((C4W) abstractC26039CPi).A00;
                                        return new C4W(bts5 != null ? new BTS(23, c29965E3gA00.invoke(bts5.A00), bts5.A01) : null);
                                    }
                                }
                            }
                        }
                        return null;
                    }
                }
                bts = (BTS) ((C4U) abstractC26039CPi).A00;
                obj2 = bts.A00;
                brg = (BRG) obj2;
                return brg == null ? null : null;
            case 11:
                C0AY c0ay6 = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    InterfaceC17470kT interfaceC17470kT6 = (InterfaceC17470kT) this.A01;
                    C23106AxD c23106AxD = (C23106AxD) this.A03;
                    BSb bSbA00 = BTS.A00(c23106AxD.A03.A00((CLL) c23106AxD.A0A.getValue()).A04);
                    C23953BSq c23953BSq = new C23953BSq(C23106AxD.A00((C23106AxD) this.A03), (BTN) ((C23106AxD) this.A03).A04.A05.getValue(), bSbA00, (CLL) ((C23106AxD) this.A03).A0A.getValue(), bSbA00.A09 ? C23106AxD.A01((C23106AxD) this.A03) : C17700kr.A00);
                    this.A00 = 1;
                    objEmit = interfaceC17470kT6.emit(c23953BSq, this);
                    objA0t = c0ay6;
                    break;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 12:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                Throwable th2 = (Throwable) this.A02;
                MetaAiThreadSummaryRepository metaAiThreadSummaryRepository = (MetaAiThreadSummaryRepository) this.A03;
                if (th2 == null) {
                    D8O.A00(metaAiThreadSummaryRepository.A08, "last_token_received");
                } else {
                    D8O d8o = metaAiThreadSummaryRepository.A08;
                    if (!(th2 instanceof CancellationException)) {
                        String message = th2.getMessage();
                        if (message == null) {
                            message = "Missing error message";
                        }
                        D8O.A01(d8o, "query_failure_reason", message);
                    }
                }
                if (((C0BN) this.A01).element) {
                    D8O.A00(((MetaAiThreadSummaryRepository) this.A03).A08, "summary_request_end");
                }
                return C0Es.A00;
            case 13:
                C0AY c0ay7 = C0AY.A02;
                i = 1;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    InterfaceC17470kT interfaceC17470kT7 = (InterfaceC17470kT) this.A01;
                    ((C28564Dcs) this.A03).A00.softReport("OxygenInstallSDK_UnexpectedException", (Throwable) this.A02);
                    DU1 du1 = new DU1();
                    this.A01 = null;
                    c0ay2 = c0ay7;
                    obj5 = du1;
                    interfaceC17470kT2 = interfaceC17470kT7;
                    this.A00 = i;
                    objEmit = interfaceC17470kT2.emit(obj5, this);
                    objA0t = c0ay2;
                    break;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 14:
                C0AY c0ay8 = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    InterfaceC17470kT interfaceC17470kT8 = (InterfaceC17470kT) this.A01;
                    ((C23105AxC) this.A03).A09.softReport("OxygenInstallSDK_UnexpectedException", (Throwable) this.A02);
                    this.A01 = null;
                    this.A00 = 1;
                    objEmit = interfaceC17470kT8.emit(null, this);
                    objA0t = c0ay8;
                    break;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 15:
                C0AY c0ay9 = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    NotesAudienceControlType notesAudienceControlType = (NotesAudienceControlType) this.A01;
                    List list6 = (List) this.A02;
                    NotesCreationFragment notesCreationFragment = (NotesCreationFragment) this.A03;
                    this.A01 = null;
                    this.A00 = 1;
                    objEmit = NotesCreationFragment.A03(notesAudienceControlType, notesCreationFragment, list6, this);
                    objA0t = c0ay9;
                    break;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 16:
                C0AY c0ay10 = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    InterfaceC17470kT interfaceC17470kT9 = (InterfaceC17470kT) this.A02;
                    InterfaceC17500kW c0Yb = this.A03 instanceof C43301vK ? new C0Yb(null, new C22372AkY(30, null), new C22479AmJ((InterfaceC17500kW) ((MetaAiRsysSdkRealTimeSession) this.A01).A0F.getValue(), 23)) : new AnonymousClass187(null, 0);
                    this.A00 = 1;
                    objEmit = C0B1.A02(this, c0Yb, interfaceC17470kT9);
                    objA0t = c0ay10;
                    break;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 17:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                Object obj15 = this.A01;
                C194979Hm c194979Hm = (C194979Hm) this.A02;
                if (obj15 instanceof BWA) {
                    AbstractC42831uN.A04(null, (C4D0) ((C26162CUt) this.A03).A02.getValue());
                } else if (c194979Hm != null) {
                    boolean zA1b = AbstractC22359AkK.A1b(AbstractC22355AkG.A0h(((C26162CUt) this.A03).A01).A07);
                    if (c194979Hm.A00 && zA1b) {
                        ((C26162CUt) this.A03).A01.A04(false);
                    } else if (c194979Hm.A01 && !zA1b) {
                        ((C26162CUt) this.A03).A01.A04(true);
                    }
                }
                return C0Es.A00;
            case 18:
                C0AY c0ay11 = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    InterfaceC17470kT interfaceC17470kT10 = (InterfaceC17470kT) this.A02;
                    C86A[] c86aArr = (C86A[]) ((Object[]) this.A03);
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    for (C86A c86a : c86aArr) {
                        linkedHashMapA10.put(AbstractC22352AkD.A0l(c86a.A01), c86a.A02);
                    }
                    AbstractC22352AkD.A1U(this.A01, linkedHashMapA10);
                    C0Es c0Es = C0Es.A00;
                    this.A00 = 1;
                    objEmit = interfaceC17470kT10.emit(c0Es, this);
                    objA0t = c0ay11;
                    break;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 19:
                C0AY c0ay12 = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    InterfaceC17470kT interfaceC17470kT11 = (InterfaceC17470kT) this.A01;
                    List list7 = (List) this.A02;
                    boolean zIsEmpty = list7.isEmpty();
                    CXW cxw = (CXW) this.A03;
                    if (zIsEmpty) {
                        cxw.A03.clear();
                        c28955DjV = new AnonymousClass187(C0Es.A00, 0);
                    } else {
                        A24 a24 = (A24) C273418w.A0D(cxw.A02);
                        C24750yX.A0G(C0RG.A00, 0);
                        if (a24.A00) {
                            C273418w.A0C(a24.A02).markerPoint(744830395, AbstractC10760Rg.A0Z("download_assets", "_start"));
                            c27203CqY = new C27203CqY(a24);
                        } else {
                            c27203CqY = null;
                        }
                        c28955DjV = new C28955DjV(2, this.A03, c27203CqY, new C18A(list7, 0));
                    }
                    this.A00 = 1;
                    objEmit = C0B1.A02(this, c28955DjV, interfaceC17470kT11);
                    objA0t = c0ay12;
                    break;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 20:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                List<C22645Ap7> list8 = (List) this.A01;
                List list9 = (List) this.A02;
                LinkedHashMap linkedHashMapA0s2 = AbstractC22352AkD.A0s(AbstractC93764aE.A03(list9));
                for (Object obj16 : list9) {
                    linkedHashMapA0s2.put(((C22645Ap7) obj16).A0C, obj16);
                }
                AvatarPowerUpArtifactoSource avatarPowerUpArtifactoSource = (AvatarPowerUpArtifactoSource) this.A03;
                objA0t = AnonymousClass001.A0t();
                for (C22645Ap7 c22645Ap73 : list8) {
                    Long l = c22645Ap73.A0C;
                    C22645Ap7 c22645Ap74 = (C22645Ap7) linkedHashMapA0s2.get(l);
                    if (c22645Ap74 != null) {
                        C273418w.A0G(avatarPowerUpArtifactoSource.A02);
                        if (l != null) {
                            int iLongValue = (int) l.longValue();
                            EnumC113145Sj enumC113145SjA00 = EnumC113145Sj.A00.A00(iLongValue);
                            Uri uri2 = c22645Ap74.A02;
                            EnumC118355hZ enumC118355hZ = c22645Ap74.A05;
                            Long lA0Z = C18O.A0Z();
                            Uri uri3 = c22645Ap73.A02;
                            EnumC118355hZ enumC118355hZ2 = c22645Ap73.A05;
                            String str23 = c22645Ap73.A0D;
                            if (str23 == null) {
                                str23 = "";
                            }
                            c39274Il3 = new C39274Il3(uri2, null, uri3, null, enumC118355hZ, enumC118355hZ2, enumC113145SjA00, lA0Z, lA0Z, str23, c22645Ap73.A0F, iLongValue, c22645Ap73.A01);
                        } else {
                            c39274Il3 = null;
                        }
                        if (c39274Il3 != null) {
                            objA0t.add(c39274Il3);
                        }
                    }
                }
                return objA0t;
            case 21:
            case 24:
            default:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                if (this.A02 == null) {
                    Object obj17 = ((C03G) this.A01).element;
                    if ((obj17 instanceof C25860CHg) && (c25860CHg2 = (C25860CHg) obj17) != null && (bto = (BTO) c25860CHg2.A00) != null) {
                        ((DAw) this.A03).A04.A02(bto.A02);
                        ((DAw) this.A03).A04.A03(bto.A02);
                    }
                }
                return C0Es.A00;
            case 22:
            case 23:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                if (this.A02 == null) {
                    Object obj18 = ((C03G) this.A01).element;
                    if ((obj18 instanceof C25860CHg) && (c25860CHg = (C25860CHg) obj18) != null && (bto = (BTO) c25860CHg.A00) != null) {
                        ((DAw) this.A03).A04.A03(bto.A02);
                    }
                }
                return C0Es.A00;
            case 25:
                C0AY c0ay13 = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    InterfaceC17470kT interfaceC17470kT12 = (InterfaceC17470kT) this.A02;
                    Object[] objArr2 = (Object[]) this.A03;
                    Object objBUd = ((C08Z) this.A01).BUd(objArr2[0], objArr2[1], objArr2[2], objArr2[3], objArr2[4], objArr2[5], objArr2[6], objArr2[7], objArr2[8], objArr2[9], objArr2[10], objArr2[11], objArr2[12]);
                    this.A00 = 1;
                    objEmit = interfaceC17470kT12.emit(objBUd, this);
                    objA0t = c0ay13;
                    break;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 26:
                C0AY c0ay14 = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    InterfaceC17470kT interfaceC17470kT13 = (InterfaceC17470kT) this.A02;
                    Object[] objArr3 = (Object[]) this.A03;
                    Object objInvoke = ((C08S) this.A01).invoke(objArr3[0], objArr3[1], objArr3[2], objArr3[3], objArr3[4], objArr3[5]);
                    this.A00 = 1;
                    objEmit = interfaceC17470kT13.emit(objInvoke, this);
                    objA0t = c0ay14;
                    break;
                }
                C0AX.A01(obj);
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29057DmO(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(3, interfaceC09350Kg);
        this.f1477$t = i;
        this.A03 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29057DmO(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(3, interfaceC09350Kg);
        this.f1477$t = i;
        this.A01 = obj;
    }
}
