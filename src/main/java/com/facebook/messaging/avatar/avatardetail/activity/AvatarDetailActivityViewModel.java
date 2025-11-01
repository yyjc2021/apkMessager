package com.facebook.messaging.avatar.avatardetail.activity;

import androidx.lifecycle.AndroidViewModel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.avatar.avatardetail.repository.PoseRepository;
import com.facebook.messaging.avatar.avatardetail.usecases.FetchUserAvatarDetail;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.user.model.UserKey;
import java.util.List;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import p000X.AbstractC22353AkE;
import p000X.AbstractC26201CYi;
import p000X.AbstractC42681u7;
import p000X.AnonymousClass001;
import p000X.BT6;
import p000X.BTS;
import p000X.C08R;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0RG;
import p000X.C0W;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C141366jS;
import p000X.C22455Alv;
import p000X.C22460Am0;
import p000X.C22613AoX;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27579Cxx;
import p000X.C27626Cys;
import p000X.C29039Dm1;
import p000X.CK4;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC12030Wt;
import p000X.InterfaceC17500kW;

/* loaded from: classes6.dex */
public final class AvatarDetailActivityViewModel extends AndroidViewModel {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public UserKey A0B;
    public InterfaceC17500kW A0C;
    public InterfaceC12030Wt A0D;
    public C0WC A0E;
    public C0WC A0F;
    public C0WF A0G;
    public boolean A0H;

    @DebugMetadata(m488c = "com.facebook.messaging.avatar.avatardetail.activity.AvatarDetailActivityViewModel$1", m489f = "AvatarDetailActivityViewModel.kt", i = {}, m490l = {HucClient.BODY_UPLOAD_TIMEOUT_SECONDS}, m491m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.facebook.messaging.avatar.avatardetail.activity.AvatarDetailActivityViewModel$1 */
    public final class C01271 extends C0NU implements C08R {
        public /* synthetic */ Object L$0;
        public /* synthetic */ Object L$1;
        public /* synthetic */ Object L$2;
        public /* synthetic */ Object L$3;
        public int label;

        public C01271(InterfaceC09350Kg interfaceC09350Kg) {
            super(5, interfaceC09350Kg);
        }

        @Override // p000X.C08R
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            C01271 c01271 = AvatarDetailActivityViewModel.this.new C01271((InterfaceC09350Kg) obj5);
            c01271.L$0 = obj;
            c01271.L$1 = obj2;
            c01271.L$2 = obj3;
            c01271.L$3 = obj4;
            return c01271.invokeSuspend(C0Es.A00);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            C0AY c0ay = C0AY.A02;
            int i = this.label;
            if (i == 0) {
                C0AX.A01(obj);
                BTS bts = (BTS) this.L$0;
                List list = (List) this.L$1;
                List list2 = (List) this.L$2;
                C141366jS c141366jS = (C141366jS) this.L$3;
                AvatarDetailActivityViewModel.this.A0E.getValue();
                boolean z = false;
                if (c141366jS != null && c141366jS.A06) {
                    z = true;
                }
                C24750yX.A0J(list, list2);
                BT6 bt6 = new BT6(bts, list, list2, z);
                C0WC c0wc = AvatarDetailActivityViewModel.this.A0E;
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 1;
                if (c0wc.emit(bt6, this) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
            }
            return C0Es.A00;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0041 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(C22455Alv c22455Alv, C22455Alv c22455Alv2, AvatarDetailActivityViewModel avatarDetailActivityViewModel, InterfaceC09350Kg interfaceC09350Kg) {
        BTS bts;
        Object objEmit;
        C0WC c0wc = avatarDetailActivityViewModel.A0E;
        BT6 bt6 = (BT6) c0wc.getValue();
        if (bt6 != null && (bts = (BTS) bt6.A02) != null) {
            C273418w.A0G(avatarDetailActivityViewModel.A0A);
            if (c22455Alv == null) {
                if (c22455Alv2 != null) {
                    c22455Alv = (C22455Alv) bts.A01;
                }
                boolean z = bt6.A03;
                List list = (List) bt6.A01;
                List list2 = (List) bt6.A00;
                C24750yX.A0J(list, list2);
                objEmit = c0wc.emit(new BT6(bts, list, list2, z), interfaceC09350Kg);
                if (objEmit == C0AY.A02) {
                    return objEmit;
                }
            } else if (c22455Alv2 == null) {
                c22455Alv2 = (C22455Alv) bts.A00;
            }
            C24750yX.A0I(c22455Alv, c22455Alv2);
            bts = new BTS(c22455Alv, c22455Alv2, 13);
            boolean z2 = bt6.A03;
            List list3 = (List) bt6.A01;
            List list22 = (List) bt6.A00;
            C24750yX.A0J(list3, list22);
            objEmit = c0wc.emit(new BT6(bts, list3, list22, z2), interfaceC09350Kg);
            if (objEmit == C0AY.A02) {
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(AvatarDetailActivityViewModel avatarDetailActivityViewModel, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoXA00;
        C27579Cxx c27579CxxA00;
        if (C22613AoX.A03(32, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoXA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(avatarDetailActivityViewModel, interfaceC09350Kg, 32);
            }
        }
        Object objA00 = c22613AoXA00.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoXA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            c27579CxxA00 = ((C27626Cys) C273418w.A0D(avatarDetailActivityViewModel.A06)).A00(C0RG.A0j);
            Object objA0D = C273418w.A0D(avatarDetailActivityViewModel.A04);
            C22613AoX.A01(avatarDetailActivityViewModel, c27579CxxA00, c22613AoXA00, 1);
            objA00 = AbstractC42681u7.A00(c22613AoXA00, AbstractC22353AkE.A14(), new C29039Dm1(objA0D, null, 5, true));
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                return C0Es.A00;
            }
            c27579CxxA00 = (C27579Cxx) c22613AoXA00.A02;
            avatarDetailActivityViewModel = (AvatarDetailActivityViewModel) c22613AoXA00.A01;
            C0AX.A01(objA00);
        }
        if (AbstractC22353AkE.A1a(objA00)) {
            c27579CxxA00.A01("empty environments");
            InterfaceC12030Wt interfaceC12030Wt = avatarDetailActivityViewModel.A0D;
            CK4 ck4 = CK4.A05;
            c22613AoXA00.A01 = null;
            c22613AoXA00.A02 = null;
            c22613AoXA00.A00 = 2;
            if (interfaceC12030Wt.emit(ck4, c22613AoXA00) == c0ay) {
                return c0ay;
            }
        } else {
            c27579CxxA00.A00();
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(AvatarDetailActivityViewModel avatarDetailActivityViewModel, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoXA00;
        C27579Cxx c27579CxxA00;
        String message;
        if (C22613AoX.A03(33, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoXA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(avatarDetailActivityViewModel, interfaceC09350Kg, 33);
            }
        }
        Object objA03 = c22613AoXA00.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoXA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA03);
            c27579CxxA00 = ((C27626Cys) C273418w.A0D(avatarDetailActivityViewModel.A06)).A00(C0RG.A00);
            C22613AoX.A01(avatarDetailActivityViewModel, c27579CxxA00, c22613AoXA00, 1);
            objA03 = A03(avatarDetailActivityViewModel, c22613AoXA00);
            if (objA03 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                return C0Es.A00;
            }
            c27579CxxA00 = (C27579Cxx) c22613AoXA00.A02;
            avatarDetailActivityViewModel = (AvatarDetailActivityViewModel) c22613AoXA00.A01;
            C0AX.A01(objA03);
        }
        AbstractC26201CYi abstractC26201CYi = (AbstractC26201CYi) objA03;
        if (abstractC26201CYi instanceof C0W) {
            Throwable thA02 = abstractC26201CYi.A02();
            if (thA02 == null || (message = thA02.getMessage()) == null) {
                message = "";
            }
            c27579CxxA00.A01(message);
            InterfaceC12030Wt interfaceC12030Wt = avatarDetailActivityViewModel.A0D;
            CK4 ck4 = CK4.A03;
            c22613AoXA00.A01 = null;
            c22613AoXA00.A02 = null;
            c22613AoXA00.A00 = 2;
            if (interfaceC12030Wt.emit(ck4, c22613AoXA00) == c0ay) {
                return c0ay;
            }
        } else {
            c27579CxxA00.A00();
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A03(AvatarDetailActivityViewModel avatarDetailActivityViewModel, InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        if (C22460Am0.A02(49, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(avatarDetailActivityViewModel, interfaceC09350Kg, 49);
            }
        }
        Object objA00 = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            FetchUserAvatarDetail fetchUserAvatarDetail = (FetchUserAvatarDetail) C273418w.A0D(avatarDetailActivityViewModel.A05);
            FbUserSession fbUserSession = avatarDetailActivityViewModel.A00;
            UserKey userKey = avatarDetailActivityViewModel.A0B;
            c22460Am0.A01 = avatarDetailActivityViewModel;
            c22460Am0.A00 = 1;
            objA00 = fetchUserAvatarDetail.A00(fbUserSession, userKey, c22460Am0);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                Object obj = c22460Am0.A01;
                C0AX.A01(objA00);
                return obj;
            }
            avatarDetailActivityViewModel = (AvatarDetailActivityViewModel) c22460Am0.A01;
            C0AX.A01(objA00);
        }
        AbstractC26201CYi abstractC26201CYi = (AbstractC26201CYi) objA00;
        if (abstractC26201CYi.A00() == null) {
            return abstractC26201CYi;
        }
        C0WC c0wc = avatarDetailActivityViewModel.A0F;
        Object objA01 = abstractC26201CYi.A01();
        c22460Am0.A01 = abstractC26201CYi;
        c22460Am0.A00 = 2;
        return c0wc.emit(objA01, c22460Am0) == c0ay ? c0ay : abstractC26201CYi;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A04(AvatarDetailActivityViewModel avatarDetailActivityViewModel, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoXA00;
        C27579Cxx c27579CxxA00;
        if (C22613AoX.A03(34, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoXA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(avatarDetailActivityViewModel, interfaceC09350Kg, 34);
            }
        }
        Object objA02 = c22613AoXA00.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoXA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA02);
            c27579CxxA00 = ((C27626Cys) C273418w.A0D(avatarDetailActivityViewModel.A06)).A00(C0RG.A0N);
            PoseRepository poseRepository = (PoseRepository) C273418w.A0D(avatarDetailActivityViewModel.A07);
            C22613AoX.A01(avatarDetailActivityViewModel, c27579CxxA00, c22613AoXA00, 1);
            objA02 = poseRepository.A02(c22613AoXA00);
            if (objA02 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                return C0Es.A00;
            }
            c27579CxxA00 = (C27579Cxx) c22613AoXA00.A02;
            avatarDetailActivityViewModel = (AvatarDetailActivityViewModel) c22613AoXA00.A01;
            C0AX.A01(objA02);
        }
        if (AbstractC22353AkE.A1a(objA02)) {
            c27579CxxA00.A01("empty poses");
            InterfaceC12030Wt interfaceC12030Wt = avatarDetailActivityViewModel.A0D;
            CK4 ck4 = CK4.A06;
            c22613AoXA00.A01 = null;
            c22613AoXA00.A02 = null;
            c22613AoXA00.A00 = 2;
            if (interfaceC12030Wt.emit(ck4, c22613AoXA00) == c0ay) {
                return c0ay;
            }
        } else {
            c27579CxxA00.A00();
        }
        return C0Es.A00;
    }
}
