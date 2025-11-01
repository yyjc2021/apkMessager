package p000X;

import android.content.Context;
import com.facebook.account.login.helper.credentialmanager.CredentialManagerFetchHelper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.avatar.coinflip.repository.AvatarCoinFlipRepository;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.quickpromotion.sdk.fetcher.ondemand.OnDemandSurfaceTriggerCache;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Arp */
/* loaded from: classes6.dex */
public final class C22797Arp extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1014$t;
    public int A00;
    public Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22797Arp(C2JG c2jg, C25169Bra c25169Bra, AvatarCoinFlipRepository avatarCoinFlipRepository, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        super(2, interfaceC09350Kg);
        this.f1014$t = 2;
        this.A03 = avatarCoinFlipRepository;
        this.A04 = c25169Bra;
        this.A05 = z;
        this.A02 = c2jg;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        boolean z;
        int i;
        switch (this.f1014$t) {
            case 0:
                obj2 = this.A04;
                obj3 = this.A02;
                obj4 = this.A01;
                obj5 = this.A03;
                z = this.A05;
                i = 0;
                break;
            case 1:
                obj3 = this.A02;
                obj5 = this.A03;
                obj4 = this.A01;
                obj2 = this.A04;
                z = this.A05;
                i = 1;
                break;
            case 2:
                AvatarCoinFlipRepository avatarCoinFlipRepository = (AvatarCoinFlipRepository) this.A03;
                C22797Arp c22797Arp = new C22797Arp((C2JG) this.A02, (C25169Bra) this.A04, avatarCoinFlipRepository, interfaceC09350Kg, this.A05);
                c22797Arp.A01 = obj;
                return c22797Arp;
            case 3:
                z = this.A05;
                obj4 = this.A01;
                obj3 = this.A02;
                obj2 = this.A04;
                obj5 = this.A03;
                i = 3;
                break;
            case 4:
                obj2 = this.A04;
                obj4 = this.A01;
                obj3 = this.A02;
                z = this.A05;
                obj5 = this.A03;
                i = 4;
                break;
            case 5:
                obj2 = this.A04;
                obj4 = this.A01;
                obj3 = this.A02;
                z = this.A05;
                obj5 = this.A03;
                i = 5;
                break;
            case 6:
                obj2 = this.A04;
                obj4 = this.A01;
                obj3 = this.A02;
                z = this.A05;
                obj5 = this.A03;
                i = 6;
                break;
            default:
                z = this.A05;
                obj2 = this.A04;
                obj5 = this.A03;
                obj4 = this.A01;
                obj3 = this.A02;
                i = 7;
                break;
        }
        return new C22797Arp(obj2, obj3, obj4, obj5, interfaceC09350Kg, i, z);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C22797Arp) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x0021, code lost:
    
        if (r1 == r0) goto L76;
     */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        C0AY c0ay;
        Object objA00;
        switch (this.f1014$t) {
            case 0:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    if (obj instanceof C0AK) {
                        C0AX.A01(obj);
                    }
                    CredentialManagerFetchHelper credentialManagerFetchHelper = (CredentialManagerFetchHelper) this.A04;
                    Context context = (Context) this.A02;
                    FbUserSession fbUserSession = (FbUserSession) this.A01;
                    List list = (List) this.A03;
                    boolean z = this.A05;
                    this.A00 = 1;
                    objA00 = credentialManagerFetchHelper.fetchCredential(context, fbUserSession, list, z, this);
                    break;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 1:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                NHB.A01((LJ5) this.A03, (NG9) this.A02, (BTP) this.A01, this.A05);
                return C0Es.A00;
            case 2:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C4D0 c4d0 = (C4D0) this.A01;
                Object obj2 = this.A03;
                Object obj3 = this.A04;
                boolean z2 = this.A05;
                AbstractC42681u7.A02(null, null, new C29039Dm1(obj2, obj3, null, 6, z2), c4d0, 3);
                AbstractC42681u7.A02(null, null, new C29040Dm2(obj2, obj3, this.A02, null, 2, z2), c4d0, 3);
                return C0Es.A00;
            case 3:
                c0ay = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(obj);
                    return obj;
                }
                C0AX.A01(obj);
                if (!this.A05) {
                    return null;
                }
                ThreadKey threadKey = (ThreadKey) this.A01;
                if (!threadKey.A15()) {
                    return AbstractC22352AkD.A0l(threadKey.A0x());
                }
                FbUserSession fbUserSession2 = (FbUserSession) this.A02;
                if (C18N.A1X(C1CO.A08(), 36325068158097486L)) {
                    AbstractC63382tr abstractC63382trA02 = AbstractC43031uk.A02(C0RG.A01);
                    C22684Apk c22684Apk = new C22684Apk(this.A03, this.A04, this.A01, fbUserSession2, (InterfaceC09350Kg) null, 28, 42);
                    this.A00 = 1;
                    Object objA002 = AbstractC42681u7.A00(this, abstractC63382trA02, c22684Apk);
                    return objA002 != c0ay ? objA002 : c0ay;
                }
                C27414Cue c27414Cue = (C27414Cue) C273418w.A0D(((C125125um) this.A04).A08);
                ThreadKey threadKey2 = (ThreadKey) this.A01;
                C24750yX.A0G(fbUserSession2, 0);
                if (threadKey2 == null || !ThreadKey.A0Y(threadKey2)) {
                    return null;
                }
                return c27414Cue.A00(fbUserSession2, threadKey2.A01).get();
            case 4:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    OnDemandSurfaceTriggerCache onDemandSurfaceTriggerCache = (OnDemandSurfaceTriggerCache) this.A04;
                    Object obj4 = this.A01;
                    MPM mpm = (MPM) this.A02;
                    boolean z3 = this.A05;
                    InterfaceC50469OUg interfaceC50469OUg = (InterfaceC50469OUg) this.A03;
                    this.A00 = 1;
                    objA00 = OnDemandSurfaceTriggerCache.A00(mpm, onDemandSurfaceTriggerCache, interfaceC50469OUg, obj4, this, z3);
                    break;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 5:
            case 6:
            default:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    OnDemandSurfaceTriggerCache onDemandSurfaceTriggerCache2 = (OnDemandSurfaceTriggerCache) this.A04;
                    InterfaceC50469OUg interfaceC50469OUg2 = (InterfaceC50469OUg) this.A03;
                    this.A00 = 1;
                    objA00 = OnDemandSurfaceTriggerCache.A01(onDemandSurfaceTriggerCache2, interfaceC50469OUg2, this);
                    break;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 7:
                C0AY c0ay2 = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    if (this.A05) {
                        IQE iqe = (IQE) this.A04;
                        long j = IQE.A08;
                        long j2 = iqe.A02;
                        this.A00 = 1;
                        if (AbstractC43451vZ.A01(this, j2) == c0ay2) {
                            return c0ay2;
                        }
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                AbstractC22352AkD.A1T(this.A03);
                C44301x5 c44301x5 = (C44301x5) this.A01;
                if (c44301x5 != null) {
                    ((C2JG) this.A02).A03(AbstractC22352AkD.A0f(AbstractC165617oR.A07(c44301x5.A01)));
                }
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22797Arp(Object obj, Object obj2, Object obj3, Object obj4, InterfaceC09350Kg interfaceC09350Kg, int i, boolean z) {
        super(2, interfaceC09350Kg);
        this.f1014$t = i;
        this.A04 = obj;
        this.A02 = obj2;
        this.A01 = obj3;
        this.A03 = obj4;
        this.A05 = z;
    }
}
