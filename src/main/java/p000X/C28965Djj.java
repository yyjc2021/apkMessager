package p000X;

import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbavatar.artifacto.AvatarArtifactRepository;
import com.facebook.fbavatar.artifacto.AvatarArtifactRepository$downloadAsset$2;
import com.facebook.messaging.aibot.psi.util.PsiUtil;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.aibot.repository.MetaAiRepository;
import com.facebook.messaging.muteng.queue.DefaultMutationEngineQueue;
import com.facebook.msgorcapinnedmessages.mca.MailboxMSGOrcaPinnedMessages$LoadViewDataOptions;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.p104rp.platform.metaai.messenger.MessengerMetaAiRealTimeSessionController;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rsys.metaaivoicestate.gen.ClientInstruction;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiBotContent;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiCaption;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiUserContent;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceState;
import com.facebook.rsys.metaaivoicestate.gen.PsiToolQueryPlan;
import com.facebook.rsys.metaaivoicestate.gen.PsiToolRequest;
import com.facebook.rsys.metaaivoicestate.gen.TurnMetaData;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.powerups.avatars.repository.datasource.AvatarPowerUpDownloader;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger;
import com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptLogger;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.Djj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28965Djj implements InterfaceC17470kT {

    /* renamed from: $t */
    public final int f1411$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C28965Djj(int i, Object obj, Object obj2, Object obj3) {
        this.f1411$t = i;
        this.A00 = obj3;
        this.A02 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0100 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(List list, InterfaceC09350Kg interfaceC09350Kg) {
        C29008Dky c29008Dky;
        List listA0q;
        Iterator it;
        C28965Djj c28965Djj;
        Iterator it2;
        InterfaceC89424Fb interfaceC89424Fb;
        C4X c4x;
        if (C29008Dky.A02(15, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i = c29008Dky.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(this, interfaceC09350Kg, 15);
            }
        }
        Object obj = c29008Dky.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c29008Dky.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            C03G c03g = (C03G) this.A01;
            List listA0q2 = AbstractC12100Xa.A0q(list, AbstractC12100Xa.A0x((Iterable) c03g.element));
            listA0q = AbstractC12100Xa.A0q((Iterable) c03g.element, AbstractC12100Xa.A0x(list));
            it = listA0q2.iterator();
            c28965Djj = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                it2 = (Iterator) c29008Dky.A03;
                list = (List) c29008Dky.A02;
                c28965Djj = (C28965Djj) c29008Dky.A01;
                C0AX.A01(obj);
                while (it2.hasNext()) {
                    InterfaceC17500kW interfaceC17500kW = (InterfaceC17500kW) it2.next();
                    InterfaceC89424Fb interfaceC89424Fb2 = (InterfaceC89424Fb) c28965Djj.A02;
                    C24750yX.A0G(interfaceC17500kW, 1);
                    C4Y c4y = new C4Y();
                    c4y.A00 = interfaceC17500kW;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c29008Dky.A01 = c28965Djj;
                    C29008Dky.A00(list, it2, null, c29008Dky, 2);
                    if (interfaceC89424Fb2.Cuo(c4y, c29008Dky) == c0ay) {
                        return c0ay;
                    }
                }
                interfaceC89424Fb = (InterfaceC89424Fb) c28965Djj.A02;
                C24750yX.A0G(list, 1);
                c4x = new C4X();
                c4x.A00 = list;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c29008Dky.A01 = null;
                c29008Dky.A02 = null;
                c29008Dky.A03 = null;
                c29008Dky.A04 = null;
                c29008Dky.A00 = 3;
                if (interfaceC89424Fb.Cuo(c4x, c29008Dky) == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            }
            it = (Iterator) c29008Dky.A04;
            listA0q = (List) c29008Dky.A03;
            list = (List) c29008Dky.A02;
            c28965Djj = (C28965Djj) c29008Dky.A01;
            C0AX.A01(obj);
        }
        while (it.hasNext()) {
            InterfaceC17500kW interfaceC17500kW2 = (InterfaceC17500kW) it.next();
            C4D0 c4d0 = (C4D0) c28965Djj.A00;
            InterfaceC89424Fb interfaceC89424Fb3 = (InterfaceC89424Fb) c28965Djj.A02;
            C42701u9 c42701u9A02 = AbstractC42681u7.A02(null, null, new C22378Ake(interfaceC17500kW2, interfaceC89424Fb3, null, 23), c4d0, 3);
            C24750yX.A0G(interfaceC17500kW2, 1);
            C4Z c4z = new C4Z();
            c4z.A01 = interfaceC17500kW2;
            c4z.A00 = c42701u9A02;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c29008Dky.A01 = c28965Djj;
            C29008Dky.A00(list, listA0q, it, c29008Dky, 1);
            if (interfaceC89424Fb3.Cuo(c4z, c29008Dky) == c0ay) {
                return c0ay;
            }
        }
        it2 = listA0q.iterator();
        while (it2.hasNext()) {
        }
        interfaceC89424Fb = (InterfaceC89424Fb) c28965Djj.A02;
        C24750yX.A0G(list, 1);
        c4x = new C4X();
        c4x.A00 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c29008Dky.A01 = null;
        c29008Dky.A02 = null;
        c29008Dky.A03 = null;
        c29008Dky.A04 = null;
        c29008Dky.A00 = 3;
        if (interfaceC89424Fb.Cuo(c4x, c29008Dky) == c0ay) {
        }
        return C0Es.A00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:345:0x07d6, code lost:
    
        if (r0 != r3) goto L365;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x05f9  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x063d  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0726  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x074c  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x07ba  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x07d9  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0839  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01d0  */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        InterfaceC89424Fb interfaceC89424Fb;
        BTP btpA00;
        HT4 ht4A0I;
        HT4 ht4A0J;
        BO9 bo9;
        C23924BRb c23924BRbA03;
        C29008Dky c29008Dky;
        Object objA00;
        Object obj2;
        int i;
        InterfaceC17470kT interfaceC17470kT;
        C22645Ap7 c22645Ap7;
        Object obj3;
        C28965Djj c28965Djj;
        C22641Ap3 c22641Ap3A00;
        Object objEmit;
        C29007Dkx c29007Dkx;
        int i2;
        int i3;
        int i4;
        InterfaceC17470kT interfaceC17470kT2;
        CUJ cuj;
        List listA0e;
        InterfaceC17470kT interfaceC17470kT3;
        C29007Dkx c29007Dkx2;
        Object bts;
        InterfaceC17470kT interfaceC17470kT4;
        C29007Dkx c29007Dkx3;
        C29007Dkx c29007Dkx4;
        int i5;
        InterfaceC17470kT interfaceC17470kT5;
        CUJ cuj2;
        C29004Dku c29004DkuA00;
        int i6;
        InterfaceC17470kT interfaceC17470kT6;
        FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLogger;
        MetaAiBotContent metaAiBotContent;
        String strA00;
        String str;
        D9q d9q;
        ClientInstruction clientInstruction;
        String str2;
        C27477Cvm c27477Cvm;
        Object value;
        C27477Cvm c27477Cvm2;
        C27477Cvm c27477Cvm3;
        List list;
        MetaAiCaption metaAiCaption;
        FOAMessagingAiVoicePromptLogger fOAMessagingAiVoicePromptLoggerA00;
        int iIntValue;
        FbUserSession fbUserSession;
        CQB cqb;
        CZ8 cz8;
        boolean z;
        MetaAiCaption metaAiCaption2;
        MetaAiCaption metaAiCaption3;
        TurnMetaData turnMetaData;
        String str3;
        InterfaceC17470kT interfaceC17470kT7;
        C29007Dkx c29007Dkx5;
        C29000Dkq c29000Dkq;
        int i7;
        Map map;
        Integer num;
        Object obj4;
        InterfaceC17470kT interfaceC17470kT8;
        C27203CqY c27203CqY;
        C28965Djj c28965Djj2 = this;
        switch (c28965Djj2.f1411$t) {
            case 0:
                if (C29008Dky.A02(3, interfaceC09350Kg)) {
                    c29008Dky = (C29008Dky) interfaceC09350Kg;
                    int i8 = c29008Dky.A00;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        c29008Dky.A00 = i8 - Integer.MIN_VALUE;
                    }
                    objA00 = c29008Dky.A05;
                    obj2 = C0AY.A02;
                    i = c29008Dky.A00;
                    if (i != 0) {
                        C0AX.A01(objA00);
                        interfaceC17470kT = (InterfaceC17470kT) c28965Djj2.A01;
                        c22645Ap7 = (C22645Ap7) obj;
                        obj3 = c22645Ap7.A0G;
                        C27601CyO c27601CyO = (C27601CyO) c28965Djj2.A02;
                        AvatarArtifactRepository avatarArtifactRepositoryA0H = AbstractC22357AkI.A0H(c27601CyO.A01);
                        File file = (File) ((CS5) C273418w.A0D(c27601CyO.A03)).A01.getValue();
                        EnumC25880CIa enumC25880CIa = EnumC25880CIa.A03;
                        c29008Dky.A01 = c28965Djj2;
                        C29008Dky.A00(interfaceC17470kT, c22645Ap7, obj3, c29008Dky, 1);
                        objA00 = AbstractC42831uN.A00(c29008Dky, new AvatarArtifactRepository$downloadAsset$2(enumC25880CIa, avatarArtifactRepositoryA0H, c22645Ap7, file, null));
                        if (objA00 != obj2) {
                            c28965Djj = c28965Djj2;
                        }
                        return obj2;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA00);
                        return C0Es.A00;
                    }
                    obj3 = c29008Dky.A04;
                    c22645Ap7 = (C22645Ap7) c29008Dky.A03;
                    interfaceC17470kT = (InterfaceC17470kT) c29008Dky.A02;
                    c28965Djj = (C28965Djj) c29008Dky.A01;
                    C0AX.A01(objA00);
                    int i9 = c22645Ap7.A01;
                    int iA02 = AbstractC22352AkD.A02(c28965Djj.A00);
                    C40208J4w c40208J4w = new C40208J4w();
                    c40208J4w.A00 = 0;
                    c40208J4w.A01 = i9;
                    c40208J4w.A03 = 1;
                    c40208J4w.A02 = iA02;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C27601CyO c27601CyO2 = (C27601CyO) c28965Djj.A02;
                    C273418w.A0G(c27601CyO2.A02);
                    JKm jKm = new JKm();
                    jKm.A00 = c40208J4w;
                    c22641Ap3A00 = C22646Ap8.A00((C22645Ap7) objA00, jKm);
                    ConcurrentHashMap concurrentHashMap = c27601CyO2.A05;
                    if (c22641Ap3A00 == null) {
                        concurrentHashMap.put(obj3, c22641Ap3A00);
                    } else {
                        concurrentHashMap.remove(obj3);
                    }
                    Boolean boolValueOf = Boolean.valueOf(c27601CyO2.A04.remove(c22645Ap7));
                    c29008Dky.A01 = null;
                    c29008Dky.A02 = null;
                    c29008Dky.A03 = null;
                    c29008Dky.A04 = null;
                    c29008Dky.A00 = 2;
                    objEmit = interfaceC17470kT.emit(boolValueOf, c29008Dky);
                    break;
                }
                c29008Dky = new C29008Dky(c28965Djj2, interfaceC09350Kg, 3);
                objA00 = c29008Dky.A05;
                obj2 = C0AY.A02;
                i = c29008Dky.A00;
                if (i != 0) {
                }
                int i92 = c22645Ap7.A01;
                int iA022 = AbstractC22352AkD.A02(c28965Djj.A00);
                C40208J4w c40208J4w2 = new C40208J4w();
                c40208J4w2.A00 = 0;
                c40208J4w2.A01 = i92;
                c40208J4w2.A03 = 1;
                c40208J4w2.A02 = iA022;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C27601CyO c27601CyO22 = (C27601CyO) c28965Djj.A02;
                C273418w.A0G(c27601CyO22.A02);
                JKm jKm2 = new JKm();
                jKm2.A00 = c40208J4w2;
                c22641Ap3A00 = C22646Ap8.A00((C22645Ap7) objA00, jKm2);
                ConcurrentHashMap concurrentHashMap2 = c27601CyO22.A05;
                if (c22641Ap3A00 == null) {
                }
                Boolean boolValueOf2 = Boolean.valueOf(c27601CyO22.A04.remove(c22645Ap7));
                c29008Dky.A01 = null;
                c29008Dky.A02 = null;
                c29008Dky.A03 = null;
                c29008Dky.A04 = null;
                c29008Dky.A00 = 2;
                objEmit = interfaceC17470kT.emit(boolValueOf2, c29008Dky);
            case 1:
                Object obj5 = ((C0AW) obj).value;
                if (C0AW.A00(obj5) != null) {
                    interfaceC89424Fb = (InterfaceC89424Fb) c28965Djj2.A00;
                    btpA00 = BTP.A00();
                    interfaceC89424Fb.DGA(btpA00);
                } else {
                    if (obj5 instanceof C0AK) {
                        obj5 = null;
                    }
                    InterfaceC50532OXf interfaceC50532OXf = (InterfaceC50532OXf) obj5;
                    if (interfaceC50532OXf != null && (ht4A0I = AbstractC22352AkD.A0I(interfaceC50532OXf)) != null && (ht4A0J = C18N.A0J(ht4A0I, C23435B8e.class, 1632566307, -1760816744)) != null && (bo9 = (BO9) ht4A0J.A0K(489985542, BO9.class, -1111471385)) != null && (c23924BRbA03 = DA8.A03((FbUserSession) c28965Djj2.A01, bo9, (ThreadKey) c28965Djj2.A02)) != null) {
                        interfaceC89424Fb = (InterfaceC89424Fb) c28965Djj2.A00;
                        btpA00 = new BTP(DKI.A00, C24750yX.A07(c23924BRbA03), 4);
                    }
                    interfaceC89424Fb.DGA(btpA00);
                }
                return C0Es.A00;
            case 2:
                if (((AnonymousClass221) obj).isLoadingFinished) {
                    C29046Dm8.A00(c28965Djj2.A01, c28965Djj2.A02, AbstractC93754aD.A10(), 33);
                    AbstractC42901uW.A02(((C4D0) c28965Djj2.A00).getCoroutineContext()).ADv(null);
                }
                return C0Es.A00;
            case 3:
                return c28965Djj2.A00((List) obj, interfaceC09350Kg);
            case 4:
                C5OA c5oa = (C5OA) obj;
                if (c5oa != null) {
                    ThreadThemeInfo threadThemeInfo = c5oa.A00;
                    if (threadThemeInfo.A0W != null || threadThemeInfo.A08 != 0) {
                        ((MetaAiRepository) c28965Djj2.A02).A06 = threadThemeInfo;
                        ((InterfaceC09350Kg) c28965Djj2.A01).resumeWith(threadThemeInfo);
                        AbstractC42831uN.A04(null, (C4D0) c28965Djj2.A00);
                    }
                }
                return C0Es.A00;
            case 5:
                if (C29007Dkx.A03(28, interfaceC09350Kg)) {
                    C29007Dkx c29007Dkx6 = (C29007Dkx) interfaceC09350Kg;
                    int i10 = c29007Dkx6.A00;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c29007Dkx6.A00 = i10 - Integer.MIN_VALUE;
                        c29007Dkx = c29007Dkx6;
                    }
                    objA00 = c29007Dkx.A03;
                    obj2 = C0AY.A02;
                    i2 = c29007Dkx.A00;
                    i3 = 3;
                    i4 = 2;
                    if (i2 != 0) {
                        C0AX.A01(objA00);
                        InterfaceC17470kT interfaceC17470kT9 = (InterfaceC17470kT) c28965Djj2.A00;
                        MailboxMSGOrcaPinnedMessages$LoadViewDataOptions mailboxMSGOrcaPinnedMessages$LoadViewDataOptions = new MailboxMSGOrcaPinnedMessages$LoadViewDataOptions();
                        AbstractC22363AkO.A1R(mailboxMSGOrcaPinnedMessages$LoadViewDataOptions);
                        F88 f88 = (F88) AbstractC165617oR.A0o(c28965Djj2.A01);
                        Db1 db1 = (Db1) c28965Djj2.A02;
                        MailboxFutureImpl mailboxFutureImplA01 = f88.A01(mailboxMSGOrcaPinnedMessages$LoadViewDataOptions, String.valueOf(db1.A01), 4096, db1.A00, true, false, false);
                        C29007Dkx.A00(c28965Djj2, interfaceC17470kT9, c29007Dkx, 1);
                        objA00 = C2C2.A00(mailboxFutureImplA01, c29007Dkx);
                        interfaceC17470kT2 = interfaceC17470kT9;
                        if (objA00 == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2 && i2 != 3) {
                                throw AnonymousClass001.A0N();
                            }
                            C0AX.A01(objA00);
                            return C0Es.A00;
                        }
                        InterfaceC17470kT interfaceC17470kT10 = (InterfaceC17470kT) c29007Dkx.A02;
                        c28965Djj2 = (C28965Djj) c29007Dkx.A01;
                        C0AX.A01(objA00);
                        interfaceC17470kT2 = interfaceC17470kT10;
                    }
                    cuj = (CUJ) objA00;
                    if (cuj != null) {
                        C112255Nq c112255NqA00 = AbstractC26460Cdu.A00(cuj);
                        c29007Dkx2 = c29007Dkx;
                        interfaceC17470kT3 = interfaceC17470kT2;
                        if (c112255NqA00 != null) {
                            Db1 db12 = (Db1) c28965Djj2.A02;
                            listA0e = AbstractC12100Xa.A0e(db12.A05, db12.A03.A00(c112255NqA00));
                            c29007Dkx3 = c29007Dkx;
                            interfaceC17470kT4 = interfaceC17470kT2;
                            bts = new BTS(C0RG.A0C, listA0e);
                            C29007Dkx.A02(c29007Dkx3, i3);
                            c29007Dkx5 = c29007Dkx3;
                            interfaceC17470kT7 = interfaceC17470kT4;
                            objEmit = interfaceC17470kT7.emit(bts, c29007Dkx5);
                            break;
                        }
                        bts = new BTS(C0RG.A0C, C17700kr.A00);
                        C29007Dkx.A02(c29007Dkx2, i4);
                        c29007Dkx5 = c29007Dkx2;
                        interfaceC17470kT7 = interfaceC17470kT3;
                        objEmit = interfaceC17470kT7.emit(bts, c29007Dkx5);
                    }
                    return C0Es.A00;
                }
                c29007Dkx = new C29007Dkx(c28965Djj2, interfaceC09350Kg, 28);
                objA00 = c29007Dkx.A03;
                obj2 = C0AY.A02;
                i2 = c29007Dkx.A00;
                i3 = 3;
                i4 = 2;
                if (i2 != 0) {
                }
                cuj = (CUJ) objA00;
                if (cuj != null) {
                }
                return C0Es.A00;
            case 6:
                if (C29007Dkx.A03(29, interfaceC09350Kg)) {
                    C29007Dkx c29007Dkx7 = (C29007Dkx) interfaceC09350Kg;
                    int i11 = c29007Dkx7.A00;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c29007Dkx7.A00 = i11 - Integer.MIN_VALUE;
                        c29007Dkx4 = c29007Dkx7;
                    }
                    objA00 = c29007Dkx4.A03;
                    obj2 = C0AY.A02;
                    i5 = c29007Dkx4.A00;
                    i3 = 3;
                    i4 = 2;
                    if (i5 != 0) {
                        C0AX.A01(objA00);
                        InterfaceC17470kT interfaceC17470kT11 = (InterfaceC17470kT) c28965Djj2.A00;
                        MailboxMSGOrcaPinnedMessages$LoadViewDataOptions mailboxMSGOrcaPinnedMessages$LoadViewDataOptions2 = new MailboxMSGOrcaPinnedMessages$LoadViewDataOptions();
                        AbstractC22363AkO.A1R(mailboxMSGOrcaPinnedMessages$LoadViewDataOptions2);
                        F88 f882 = (F88) AbstractC165617oR.A0o(c28965Djj2.A01);
                        C28455Db3 c28455Db3 = (C28455Db3) c28965Djj2.A02;
                        MailboxFutureImpl mailboxFutureImplA012 = f882.A01(mailboxMSGOrcaPinnedMessages$LoadViewDataOptions2, String.valueOf(c28455Db3.A02), 0, c28455Db3.A01, true, false, false);
                        C29007Dkx.A00(c28965Djj2, interfaceC17470kT11, c29007Dkx4, 1);
                        objA00 = C2C2.A00(mailboxFutureImplA012, c29007Dkx4);
                        interfaceC17470kT5 = interfaceC17470kT11;
                        if (objA00 == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i5 != 1) {
                            if (i5 != 2 && i5 != 3) {
                                throw AnonymousClass001.A0N();
                            }
                            C0AX.A01(objA00);
                            return C0Es.A00;
                        }
                        InterfaceC17470kT interfaceC17470kT12 = (InterfaceC17470kT) c29007Dkx4.A02;
                        c28965Djj2 = (C28965Djj) c29007Dkx4.A01;
                        C0AX.A01(objA00);
                        interfaceC17470kT5 = interfaceC17470kT12;
                    }
                    cuj2 = (CUJ) objA00;
                    if (cuj2 != null) {
                        C112255Nq c112255NqA002 = AbstractC26461Cdv.A00(cuj2);
                        c29007Dkx2 = c29007Dkx4;
                        interfaceC17470kT3 = interfaceC17470kT5;
                        if (c112255NqA002 != null) {
                            listA0e = ((C28455Db3) c28965Djj2.A02).A04.A00(c112255NqA002);
                            c29007Dkx3 = c29007Dkx4;
                            interfaceC17470kT4 = interfaceC17470kT5;
                            bts = new BTS(C0RG.A0C, listA0e);
                            C29007Dkx.A02(c29007Dkx3, i3);
                            c29007Dkx5 = c29007Dkx3;
                            interfaceC17470kT7 = interfaceC17470kT4;
                            objEmit = interfaceC17470kT7.emit(bts, c29007Dkx5);
                            break;
                        }
                        bts = new BTS(C0RG.A0C, C17700kr.A00);
                        C29007Dkx.A02(c29007Dkx2, i4);
                        c29007Dkx5 = c29007Dkx2;
                        interfaceC17470kT7 = interfaceC17470kT3;
                        objEmit = interfaceC17470kT7.emit(bts, c29007Dkx5);
                    }
                    return C0Es.A00;
                }
                c29007Dkx4 = new C29007Dkx(c28965Djj2, interfaceC09350Kg, 29);
                objA00 = c29007Dkx4.A03;
                obj2 = C0AY.A02;
                i5 = c29007Dkx4.A00;
                i3 = 3;
                i4 = 2;
                if (i5 != 0) {
                }
                cuj2 = (CUJ) objA00;
                if (cuj2 != null) {
                }
                return C0Es.A00;
            case 7:
                if (C29004Dku.A02(26, interfaceC09350Kg)) {
                    c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
                    int i12 = c29004DkuA00.A00;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        c29004DkuA00.A00 = i12 - Integer.MIN_VALUE;
                    }
                    objA00 = c29004DkuA00.A02;
                    obj2 = C0AY.A02;
                    i6 = c29004DkuA00.A00;
                    if (i6 != 0) {
                        C0AX.A01(objA00);
                        interfaceC17470kT6 = (InterfaceC17470kT) c28965Djj2.A01;
                        DefaultMutationEngineQueue defaultMutationEngineQueue = (DefaultMutationEngineQueue) c28965Djj2.A02;
                        List list2 = (List) c28965Djj2.A00;
                        c29004DkuA00.A01 = interfaceC17470kT6;
                        c29004DkuA00.A00 = 1;
                        objA00 = ((C105324x4) C273418w.A0D(defaultMutationEngineQueue.A00)).A00(defaultMutationEngineQueue.A02, list2);
                        if (objA00 == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i6 != 1) {
                            if (i6 != 2) {
                                throw AnonymousClass001.A0N();
                            }
                            C0AX.A01(objA00);
                            return C0Es.A00;
                        }
                        interfaceC17470kT6 = (InterfaceC17470kT) c29004DkuA00.A01;
                        C0AX.A01(objA00);
                    }
                    c29004DkuA00.A01 = null;
                    c29004DkuA00.A00 = 2;
                    objEmit = interfaceC17470kT6.emit(objA00, c29004DkuA00);
                    break;
                }
                c29004DkuA00 = C29004Dku.A00(c28965Djj2, interfaceC09350Kg, 26);
                objA00 = c29004DkuA00.A02;
                obj2 = C0AY.A02;
                i6 = c29004DkuA00.A00;
                if (i6 != 0) {
                }
                c29004DkuA00.A01 = null;
                c29004DkuA00.A00 = 2;
                objEmit = interfaceC17470kT6.emit(objA00, c29004DkuA00);
            case 8:
                C03G c03g = (C03G) c28965Djj2.A01;
                InterfaceC880948m interfaceC880948m = (InterfaceC880948m) c03g.element;
                if (interfaceC880948m != null) {
                    interfaceC880948m.ADv(null);
                }
                c03g.element = AbstractC42681u7.A02(null, null, new C22556Anb(obj, c28965Djj2.A02, (InterfaceC09350Kg) null, 0), (C4D0) c28965Djj2.A00, 3);
                return C0Es.A00;
            case 9:
                CZ8 cz82 = (CZ8) obj;
                C4CT c4ct = cz82.A00;
                MetaAiVoiceState metaAiVoiceState = cz82.A01;
                CQB cqbA00 = D1J.A00(c4ct, metaAiVoiceState);
                MessengerMetaAiRealTimeSessionController messengerMetaAiRealTimeSessionController = (MessengerMetaAiRealTimeSessionController) c28965Djj2.A02;
                C273418w.A0G(messengerMetaAiRealTimeSessionController.A01);
                FbUserSession fbUserSession2 = messengerMetaAiRealTimeSessionController.A00;
                if ((C18N.A1X(C1CO.A0B(fbUserSession2, 0), 36323964355040309L) || C18N.A1X(C1CO.A03(), 72341950942289938L)) && (fOAMessagingAiVoiceLogger = (FOAMessagingAiVoiceLogger) c28965Djj2.A00) != null) {
                    fOAMessagingAiVoiceLogger.trackVoiceResponse(D1J.A00(c4ct, metaAiVoiceState), (metaAiVoiceState == null || (metaAiBotContent = metaAiVoiceState.botContent) == null) ? null : metaAiBotContent.botResponseId);
                }
                C24750yX.A0G(fbUserSession2, 0);
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionAhw = messengerMetaAiRealTimeSessionController.Ahw();
                FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLogger2 = (FOAMessagingAiVoiceLogger) c28965Djj2.A00;
                MetaAiVoiceState metaAiVoiceState2 = cz82.A01;
                Integer numValueOf = (metaAiVoiceState2 == null || (turnMetaData = metaAiVoiceState2.turnMetaData) == null || (str3 = turnMetaData.turnUuid) == null) ? null : Integer.valueOf(str3.hashCode());
                FOAMessagingAiVoicePromptLogger fOAMessagingAiVoicePromptLoggerA002 = TRe.A00(fbUserSession2, T8L.A00);
                if (fOAMessagingAiVoicePromptLoggerA002 != null) {
                    fOAMessagingAiVoicePromptLoggerA002.markerPointVoiceSessionStatus(cqbA00);
                }
                if (numValueOf != null && !numValueOf.equals(T8L.A00)) {
                    if ((cqbA00.equals(C25868CHo.A00) || cqbA00.equals(C25870CHq.A00)) && ((fOAMessagingAiVoicePromptLoggerA00 = TRe.A00(fbUserSession2, numValueOf)) == null || !fOAMessagingAiVoicePromptLoggerA00.isMarkerOn())) {
                        if (fOAMessagingAiVoicePromptLoggerA002 != null) {
                            if (fOAMessagingAiVoicePromptLoggerA002.isFirstResponseReceived()) {
                                fOAMessagingAiVoicePromptLoggerA002.onEndFlowSucceed("User starts a new prompt");
                            } else {
                                fOAMessagingAiVoicePromptLoggerA002.onEndFlowCancel("User starts a new prompt");
                            }
                        }
                        iIntValue = numValueOf.intValue();
                        fbUserSession = fbUserSession2;
                        cqb = cqbA00;
                        cz8 = cz82;
                        z = false;
                    } else {
                        if (!cqbA00.equals(C25866CHm.A00)) {
                            MetaAiVoiceState metaAiVoiceState3 = cz82.A01;
                            String str4 = null;
                            if (metaAiVoiceState3 != null) {
                                MetaAiUserContent metaAiUserContent = metaAiVoiceState3.userContent;
                                String str5 = (metaAiUserContent == null || (metaAiCaption3 = metaAiUserContent.caption) == null) ? null : metaAiCaption3.text;
                                MetaAiBotContent metaAiBotContent2 = metaAiVoiceState3.botContent;
                                if (metaAiBotContent2 != null && (metaAiCaption2 = metaAiBotContent2.caption) != null) {
                                    str4 = metaAiCaption2.text;
                                }
                                if (str5 == null && str4 != null && cqbA00.equals(C25869CHp.A00)) {
                                    if (fOAMessagingAiVoicePromptLoggerA002 != null) {
                                        if (fOAMessagingAiVoicePromptLoggerA002.isFirstResponseReceived()) {
                                            fOAMessagingAiVoicePromptLoggerA002.onEndFlowSucceed("proactive_prompt_complete");
                                        } else {
                                            fOAMessagingAiVoicePromptLoggerA002.onEndFlowCancel("User starts a new prompt");
                                        }
                                    }
                                    iIntValue = numValueOf.intValue();
                                    fbUserSession = fbUserSession2;
                                    cqb = cqbA00;
                                    cz8 = cz82;
                                    z = true;
                                }
                            }
                        } else if (fOAMessagingAiVoicePromptLoggerA002 != null) {
                            str = "response_complete";
                            fOAMessagingAiVoicePromptLoggerA002.onEndFlowSucceed(str);
                        }
                        if (!(c4ct instanceof BWA)) {
                        }
                        d9q = messengerMetaAiRealTimeSessionController.A09;
                        if (d9q == null) {
                        }
                    }
                    T8L.A00(metaAiRsysSdkRealTimeSessionAhw, fOAMessagingAiVoiceLogger2, fbUserSession, cqb, cz8, iIntValue, z);
                    if (!(c4ct instanceof BWA)) {
                    }
                    d9q = messengerMetaAiRealTimeSessionController.A09;
                    if (d9q == null) {
                    }
                } else if (cqbA00 instanceof C25865CHl) {
                    if (((C25865CHl) cqbA00).A00) {
                        str = "user_ends_voice_session";
                        if (fOAMessagingAiVoicePromptLoggerA002 != null) {
                            if (!fOAMessagingAiVoicePromptLoggerA002.isFirstResponseReceived()) {
                                fOAMessagingAiVoicePromptLoggerA002.onEndFlowCancel("user_ends_voice_session");
                            } else {
                                fOAMessagingAiVoicePromptLoggerA002.onEndFlowSucceed(str);
                            }
                        }
                    } else if (fOAMessagingAiVoicePromptLoggerA002 != null) {
                        strA00 = "connection_dropped";
                        fOAMessagingAiVoicePromptLoggerA002.onEndFlowFail(strA00);
                    }
                    if (!(c4ct instanceof BWA)) {
                        BWA bwa = (BWA) c4ct;
                        FbUserSession fbUserSession3 = messengerMetaAiRealTimeSessionController.A00;
                        C24750yX.A0G(fbUserSession3, 0);
                        FOAMessagingAiVoicePromptLogger fOAMessagingAiVoicePromptLoggerA003 = TRe.A00(fbUserSession3, T8L.A00);
                        if (fOAMessagingAiVoicePromptLoggerA003 != null) {
                            if (fOAMessagingAiVoicePromptLoggerA003.isFirstResponseReceived()) {
                                fOAMessagingAiVoicePromptLoggerA003.onEndFlowSucceed("user_ends_voice_session");
                            } else {
                                fOAMessagingAiVoicePromptLoggerA003.onEndFlowCancel("user_ends_voice_session");
                            }
                        }
                        T8L.A00 = null;
                        if (fOAMessagingAiVoiceLogger2 != null) {
                            fOAMessagingAiVoiceLogger2.markerPointEndObservingSession();
                            fOAMessagingAiVoiceLogger2.annotateConnectionEndReason(String.valueOf(bwa.A00));
                            fOAMessagingAiVoiceLogger2.annotateConnectionEndSubreason(bwa.A01);
                            fOAMessagingAiVoiceLogger2.annotateIsConnectionDropped(bwa.A02);
                        }
                        C43021uj c43021uj = (C43021uj) C273418w.A0D(messengerMetaAiRealTimeSessionController.A07);
                        c43021uj.A02(false);
                        c43021uj.A0G.D60(null);
                        InterfaceC880948m interfaceC880948m2 = messengerMetaAiRealTimeSessionController.A0I;
                        if (interfaceC880948m2 != null) {
                            interfaceC880948m2.ADv(null);
                        }
                        messengerMetaAiRealTimeSessionController.A0I = null;
                        InterfaceC880948m interfaceC880948m3 = messengerMetaAiRealTimeSessionController.A0H;
                        if (interfaceC880948m3 != null) {
                            interfaceC880948m3.ADv(null);
                        }
                        messengerMetaAiRealTimeSessionController.A0H = null;
                        if (fOAMessagingAiVoiceLogger2 != null) {
                            if (fOAMessagingAiVoiceLogger2.isInitialConnectionConnected()) {
                                fOAMessagingAiVoiceLogger2.onEndFlowSucceed();
                            } else {
                                fOAMessagingAiVoiceLogger2.onEndFlowCancel("user_cancelled_before_connected");
                            }
                        }
                        D9q d9q2 = messengerMetaAiRealTimeSessionController.A09;
                        if (d9q2 != null) {
                            d9q2.A0E = false;
                            d9q2.A0A = null;
                            D3W d3w = (D3W) d9q2.A0C.getValue();
                            d3w.A03.post(new RunnableC28658Deh(d3w));
                        }
                    } else if ((c4ct instanceof C43301vK) && fOAMessagingAiVoiceLogger2 != null) {
                        fOAMessagingAiVoiceLogger2.markerPointObserverInitialConnectionConnected();
                    }
                    d9q = messengerMetaAiRealTimeSessionController.A09;
                    if (d9q == null) {
                        if (metaAiVoiceState != null) {
                            CQB cqbA002 = D1J.A00(cz82.A00, metaAiVoiceState);
                            if (C24750yX.areEqual(cqbA002, C25868CHo.A00)) {
                                C273418w.A0C(d9q.A03).dropAllInstancesOfMarker(544418043);
                                d9q.A00 = new Random().nextInt();
                                C273418w.A0C(d9q.A03).markerStart(544418043, d9q.A00);
                                C273418w.A0C(d9q.A03).markerAnnotate(544418043, d9q.A00, AbstractC93724aA.A00(1510), "voice");
                            } else if (C24750yX.areEqual(cqbA002, C25869CHp.A00)) {
                                FbUserSession fbUserSession4 = d9q.A01;
                                if (C18N.A1X(C1CO.A08(), 36325665159797432L)) {
                                    PsiToolRequest psiToolRequest = metaAiVoiceState.psiToolRequest;
                                    PsiToolQueryPlan psiToolQueryPlan = psiToolRequest != null ? psiToolRequest.psiToolQueryPlan : null;
                                    MetaAiUserContent metaAiUserContent2 = metaAiVoiceState.userContent;
                                    if (metaAiUserContent2 == null || (metaAiCaption = metaAiUserContent2.caption) == null || (str2 = metaAiCaption.text) == null) {
                                        str2 = "";
                                    }
                                    if (psiToolRequest == null || psiToolQueryPlan == null) {
                                        if (d9q.A0D) {
                                            TurnMetaData turnMetaData2 = metaAiVoiceState.turnMetaData;
                                            if (!C24750yX.areEqual(turnMetaData2 != null ? turnMetaData2.turnUuid : null, d9q.A08)) {
                                                WeakReference weakReference = d9q.A0A;
                                                if (weakReference != null && (c27477Cvm = (C27477Cvm) weakReference.get()) != null) {
                                                    C23154Ay6 c23154Ay6 = c27477Cvm.A00;
                                                    long j = C23154Ay6.A0k;
                                                    C0WC c0wc = c23154Ay6.A0V;
                                                    if (((C22606AoP) c0wc.getValue()).A04 != null) {
                                                        do {
                                                            value = c0wc.getValue();
                                                        } while (!c0wc.AH4(value, C22606AoP.A00(null, null, null, null, null, null, null, null, null, (C22606AoP) value, null, null, null, null, null, null, null, null, null, null, 0, -1, 119, false, false, false, false, false, false, false, false, true, false)));
                                                    }
                                                }
                                                d9q.A0D = false;
                                            }
                                            TurnMetaData turnMetaData3 = metaAiVoiceState.turnMetaData;
                                            d9q.A08 = turnMetaData3 != null ? turnMetaData3.turnUuid : null;
                                            C273418w.A0C(d9q.A03).markerEnd(544418043, d9q.A00, (short) 2);
                                        } else {
                                            TurnMetaData turnMetaData4 = metaAiVoiceState.turnMetaData;
                                            if (!C24750yX.areEqual(turnMetaData4 != null ? turnMetaData4.turnUuid : null, d9q.A08)) {
                                                C273418w.A0C(d9q.A03).markerDrop(544418043, d9q.A00);
                                                d9q.A0D = false;
                                                d9q.A08 = null;
                                                d9q.A07 = null;
                                                WeakReference weakReference2 = d9q.A0A;
                                                if (weakReference2 != null && (c27477Cvm2 = (C27477Cvm) weakReference2.get()) != null) {
                                                    c27477Cvm2.A00(null, null, false);
                                                }
                                            }
                                        }
                                    } else if (psiToolQueryPlan.queries.isEmpty() || str2.length() == 0) {
                                        d9q.A07 = null;
                                        WeakReference weakReference3 = d9q.A0A;
                                        if (weakReference3 != null && (c27477Cvm3 = (C27477Cvm) weakReference3.get()) != null) {
                                            c27477Cvm3.A00(null, null, false);
                                        }
                                        d9q.A0D = false;
                                        d9q.A08 = null;
                                        C273418w.A0C(d9q.A03).markerDrop(544418043, d9q.A00);
                                    } else {
                                        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = d9q.A06.A0A;
                                        if (metaAiRsysSdkRealTimeSession != null) {
                                            metaAiRsysSdkRealTimeSession.A02(8);
                                        }
                                        C273418w.A0C(d9q.A03).markerPoint(544418043, d9q.A00, "psi_query_plan_received");
                                        ArrayList arrayList = psiToolQueryPlan.conversations;
                                        C24750yX.A0B(arrayList);
                                        if (C24750yX.areEqual(AbstractC12100Xa.A0V(arrayList), "ALL")) {
                                            list = C17700kr.A00;
                                        } else {
                                            list = psiToolQueryPlan.conversations;
                                            C24750yX.A0B(list);
                                        }
                                        ArrayList arrayList2 = psiToolQueryPlan.queries;
                                        C24750yX.A0B(arrayList2);
                                        Long l = psiToolQueryPlan.timeStart;
                                        Long l2 = l != null ? l : null;
                                        Long l3 = psiToolQueryPlan.timeEnd;
                                        PsiUtil.A07(fbUserSession4, psiToolQueryPlan.distanceThreshold != null ? Double.valueOf(r2.intValue()) : null, psiToolQueryPlan.maxRelevant, psiToolQueryPlan.maxRelevantPerQuery, psiToolQueryPlan.minRelevantPerQuery, psiToolQueryPlan.contextWindowAbove, psiToolQueryPlan.contextWindowBelow, psiToolQueryPlan.includeLastNMessages, psiToolQueryPlan.maxTotal, l2, l3 != null ? l3 : null, psiToolQueryPlan.queryType, list, arrayList2, new HK9(metaAiVoiceState, d9q, psiToolQueryPlan, str2, 17));
                                    }
                                }
                            }
                            clientInstruction = metaAiVoiceState.clientInstruction;
                            if (clientInstruction != null) {
                                D45.A00.A00(fbUserSession2, (MetaAiRsysSdkRealTimeSession) c28965Djj2.A01, clientInstruction);
                            }
                        }
                    } else if (metaAiVoiceState != null) {
                        clientInstruction = metaAiVoiceState.clientInstruction;
                        if (clientInstruction != null) {
                        }
                    }
                } else {
                    if (cqbA00 instanceof C25864CHk) {
                        if (fOAMessagingAiVoicePromptLoggerA002 != null) {
                            strA00 = AbstractC26614Cge.A00(((C25864CHk) cqbA00).A00);
                            fOAMessagingAiVoicePromptLoggerA002.onEndFlowFail(strA00);
                        }
                    } else if ((cqbA00 instanceof C25869CHp) && fOAMessagingAiVoicePromptLoggerA002 != null) {
                        fOAMessagingAiVoicePromptLoggerA002.markerPointFirstResponseReceived();
                    }
                    if (!(c4ct instanceof BWA)) {
                    }
                    d9q = messengerMetaAiRealTimeSessionController.A09;
                    if (d9q == null) {
                    }
                }
                return C0Es.A00;
            case 10:
                if (C29000Dkq.A00(6, interfaceC09350Kg)) {
                    C29000Dkq c29000Dkq2 = (C29000Dkq) interfaceC09350Kg;
                    int i13 = c29000Dkq2.A00;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        c29000Dkq2.A00 = i13 - Integer.MIN_VALUE;
                        c29000Dkq = c29000Dkq2;
                    }
                    objA00 = c29000Dkq.A06;
                    obj2 = C0AY.A02;
                    i7 = c29000Dkq.A00;
                    if (i7 != 0) {
                        C0AX.A01(objA00);
                        InterfaceC17470kT interfaceC17470kT13 = (InterfaceC17470kT) c28965Djj2.A01;
                        C39274Il3 c39274Il3 = (C39274Il3) obj;
                        CXW cxw = (CXW) c28965Djj2.A02;
                        map = cxw.A03;
                        Integer numA0k = AbstractC22352AkD.A0k(c39274Il3.A01);
                        AvatarPowerUpDownloader avatarPowerUpDownloader = (AvatarPowerUpDownloader) cxw.A06.getValue();
                        c29000Dkq.A01 = c28965Djj2;
                        c29000Dkq.A02 = interfaceC17470kT13;
                        c29000Dkq.A03 = c39274Il3;
                        c29000Dkq.A04 = map;
                        c29000Dkq.A05 = numA0k;
                        c29000Dkq.A00 = 1;
                        objA00 = avatarPowerUpDownloader.A01(c39274Il3, c29000Dkq);
                        interfaceC17470kT8 = interfaceC17470kT13;
                        obj4 = c39274Il3;
                        num = numA0k;
                        if (objA00 == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i7 != 1) {
                            if (i7 != 2) {
                                throw AnonymousClass001.A0N();
                            }
                            C0AX.A01(objA00);
                            return C0Es.A00;
                        }
                        Object obj6 = c29000Dkq.A05;
                        map = (Map) c29000Dkq.A04;
                        Object obj7 = c29000Dkq.A03;
                        InterfaceC17470kT interfaceC17470kT14 = (InterfaceC17470kT) c29000Dkq.A02;
                        c28965Djj2 = (C28965Djj) c29000Dkq.A01;
                        C0AX.A01(objA00);
                        interfaceC17470kT8 = interfaceC17470kT14;
                        obj4 = obj7;
                        num = obj6;
                    }
                    if (objA00 != null) {
                        obj4 = objA00;
                    }
                    map.put(num, obj4);
                    c27203CqY = (C27203CqY) c28965Djj2.A00;
                    if (c27203CqY == null) {
                        if (!c27203CqY.A00.getAndSet(true)) {
                            C273418w.A0C(c27203CqY.A01.A02).markerPoint(744830395, AbstractC10760Rg.A0Z("download_assets", "_end"), AbstractC93744aC.A0r("success"));
                        }
                        bts = C0Es.A00;
                    } else {
                        bts = null;
                    }
                    c29000Dkq.A01 = null;
                    c29000Dkq.A02 = null;
                    c29000Dkq.A03 = null;
                    c29000Dkq.A04 = null;
                    c29000Dkq.A05 = null;
                    c29000Dkq.A00 = 2;
                    c29007Dkx5 = c29000Dkq;
                    interfaceC17470kT7 = interfaceC17470kT8;
                    objEmit = interfaceC17470kT7.emit(bts, c29007Dkx5);
                    break;
                }
                c29000Dkq = new C29000Dkq(c28965Djj2, interfaceC09350Kg, 6);
                objA00 = c29000Dkq.A06;
                obj2 = C0AY.A02;
                i7 = c29000Dkq.A00;
                if (i7 != 0) {
                }
                if (objA00 != null) {
                }
                map.put(num, obj4);
                c27203CqY = (C27203CqY) c28965Djj2.A00;
                if (c27203CqY == null) {
                }
                c29000Dkq.A01 = null;
                c29000Dkq.A02 = null;
                c29000Dkq.A03 = null;
                c29000Dkq.A04 = null;
                c29000Dkq.A05 = null;
                c29000Dkq.A00 = 2;
                c29007Dkx5 = c29000Dkq;
                interfaceC17470kT7 = interfaceC17470kT8;
                objEmit = interfaceC17470kT7.emit(bts, c29007Dkx5);
            default:
                List<C39274Il3> list3 = (List) obj;
                C9LX c9lx = (C9LX) c28965Djj2.A02;
                ArrayList arrayListA1R = AnonymousClass177.A1R(list3);
                for (C39274Il3 c39274Il32 : list3) {
                    String str6 = c9lx.A04;
                    C113905Vz c113905Vz = new C113905Vz();
                    c113905Vz.A03(c39274Il32.A08.name());
                    c113905Vz.A02 = str6;
                    c113905Vz.A01(AM6.A00, new C9IU(c39274Il32));
                    c113905Vz.A0G = true;
                    C5W2 c5w2 = new C5W2(c113905Vz);
                    Capabilities capabilities = Capabilities.A02;
                    C6ER c6er = C6ER.A05;
                    Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                    arrayListA1R.add(AbstractC165637oT.A0q(capabilities, c6er, c5w2));
                }
                AbstractC22352AkD.A1U(c28965Djj2.A00, arrayListA1R);
                if (!arrayListA1R.isEmpty()) {
                    ((A24) c28965Djj2.A01).A01(C9WX.A00);
                }
                return C0Es.A00;
        }
    }
}
