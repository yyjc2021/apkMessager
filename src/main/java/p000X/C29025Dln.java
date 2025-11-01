package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService;
import com.facebook.msys.mca.MailboxFeature;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Dln */
/* loaded from: classes6.dex */
public final class C29025Dln extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1445$t;
    public int A00;
    public Object A01;
    public final Object A02;
    public final String A03;
    public final boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29025Dln(Object obj, String str, InterfaceC09350Kg interfaceC09350Kg, int i, boolean z) {
        super(2, interfaceC09350Kg);
        this.f1445$t = i;
        this.A02 = obj;
        this.A03 = str;
        this.A04 = z;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        String str;
        boolean z;
        int i;
        boolean z2;
        Object obj3;
        String str2;
        Object obj4;
        int i2;
        switch (this.f1445$t) {
            case 0:
                obj2 = this.A02;
                str = this.A03;
                z = this.A04;
                i = 0;
                break;
            case 1:
                obj2 = this.A02;
                str = this.A03;
                z = this.A04;
                i = 1;
                break;
            case 2:
                z2 = this.A04;
                obj3 = this.A02;
                str2 = this.A03;
                obj4 = this.A01;
                i2 = 2;
                return new C29025Dln(obj3, obj4, str2, interfaceC09350Kg, i2, z2);
            default:
                obj3 = this.A02;
                obj4 = this.A01;
                str2 = this.A03;
                z2 = this.A04;
                i2 = 3;
                return new C29025Dln(obj3, obj4, str2, interfaceC09350Kg, i2, z2);
        }
        C29025Dln c29025Dln = new C29025Dln(obj2, str, interfaceC09350Kg, i, z);
        c29025Dln.A01 = obj;
        return c29025Dln;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29025Dln) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x00e4, code lost:
    
        if (r1.Bcs(r20) == r0) goto L94;
     */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0090 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00e6 A[PHI: r0
      0x00e6: PHI (r0v10 X.0AY) = (r0v1 X.0AY), (r0v11 X.0AY) binds: [B:93:0x00e4, B:79:0x008e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay;
        InterfaceC17470kT interfaceC17470kT;
        Object objCollect;
        AbstractC62092re abstractC62092reA04;
        Object objA00;
        switch (this.f1445$t) {
            case 0:
                c0ay = C0AY.A02;
                int i = this.A00;
                if (i == 0) {
                    C0AX.A01(obj);
                    interfaceC17470kT = (InterfaceC17470kT) this.A01;
                    Map map = ((AiBotImmersiveRepository) this.A02).A07;
                    String str = this.A03;
                    if (map.containsKey(str) && (r1 = (InterfaceC880948m) map.get(str)) != null) {
                        this.A01 = interfaceC17470kT;
                        this.A00 = 1;
                        break;
                    }
                } else {
                    if (i != 1) {
                        C0AX.A01(obj);
                        return C0Es.A00;
                    }
                    interfaceC17470kT = (InterfaceC17470kT) this.A01;
                    C0AX.A01(obj);
                }
                AiBotImmersiveRepository aiBotImmersiveRepository = (AiBotImmersiveRepository) this.A02;
                String str2 = this.A03;
                C23924BRb c23924BRbA00 = aiBotImmersiveRepository.A04.A00(str2);
                if (c23924BRbA00 == null || !this.A04) {
                    AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService = aiBotImmersiveRepository.A05;
                    Context context = FbInjector.A02;
                    C24750yX.A0C(context);
                    FbUserSession fbUserSession = aiBotImmersiveRepository.A00;
                    boolean z = this.A04;
                    C24750yX.A0G(fbUserSession, 1);
                    C24750yX.A0G(str2, 2);
                    C0G7 c0g7A00 = C0G6.A00(new C29019DlS(aiBotImmersivePreviewFetchService, fbUserSession, context, str2, null, 0, z));
                    C22376Akc c22376Akc = new C22376Akc(interfaceC17470kT, aiBotImmersiveRepository, 11);
                    this.A01 = null;
                    this.A00 = 3;
                    objCollect = c0g7A00.collect(c22376Akc, this);
                } else {
                    AbstractC22357AkI.A0O(aiBotImmersiveRepository.A03).A0D("single_bot_immersive_query_local_cache_hit");
                    BTP btp = new BTP(DKI.A00, C24750yX.A07(c23924BRbA00), 4);
                    this.A01 = null;
                    this.A00 = 2;
                    objCollect = interfaceC17470kT.emit(btp, this);
                }
                if (objCollect == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 1:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C4D0 c4d0 = (C4D0) this.A01;
                C23132Axj c23132Axj = (C23132Axj) this.A02;
                C23132Axj.A00(c23132Axj);
                c23132Axj.A02 = AbstractC42681u7.A02(null, null, new C29016DlC(c23132Axj, this.A03, null, 3, this.A04), c4d0, 3);
                return C0Es.A00;
            case 2:
                c0ay = C0AY.A02;
                int i2 = this.A00;
                if (i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C0AX.A01(obj);
                if (this.A04) {
                    abstractC62092reA04 = ((C37781kC) this.A02).A06(this.A03);
                    this.A00 = 1;
                } else {
                    MailboxFeature mailboxFeature = (MailboxFeature) this.A01;
                    String str3 = this.A03;
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                    abstractC62092reA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                    C18P.A1A(abstractC62092reA04, interfaceExecutorC879147rARm, new C49638Nry(mailboxFeature, abstractC62092reA04, str3, 3), false);
                    this.A00 = 2;
                }
                objA00 = C2C2.A00(abstractC62092reA04, this);
                return objA00 == c0ay ? objA00 : c0ay;
            default:
                c0ay = C0AY.A02;
                int i3 = this.A00;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C0AX.A01(obj);
                ImagineGenerationImageRepository imagineGenerationImageRepository = (ImagineGenerationImageRepository) this.A02;
                ImagineNetworkService imagineNetworkService = imagineGenerationImageRepository.A08;
                C40957JZm c40957JZm = (C40957JZm) this.A01;
                String str4 = c40957JZm.A04;
                ImageAspectRatio imageAspectRatio = imagineGenerationImageRepository.A07;
                boolean z2 = imagineGenerationImageRepository.A0J;
                EnumC40013Iyc enumC40013Iyc = c40957JZm.A01;
                String str5 = this.A03;
                String str6 = c40957JZm.A03;
                EnumC40037IzD enumC40037IzD = imagineGenerationImageRepository.A02;
                boolean z3 = this.A04;
                this.A00 = 1;
                objA00 = imagineNetworkService.A06(enumC40037IzD, enumC40013Iyc, imageAspectRatio, str4, str5, str6, this, z2, z3);
                if (objA00 == c0ay) {
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29025Dln(Object obj, Object obj2, String str, InterfaceC09350Kg interfaceC09350Kg, int i, boolean z) {
        super(2, interfaceC09350Kg);
        this.f1445$t = i;
        this.A02 = obj;
        this.A01 = obj2;
        this.A03 = str;
        this.A04 = z;
    }
}
