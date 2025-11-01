package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.accountsyncedfields.mca.MailboxAccountSyncedFieldsJNI;
import com.facebook.characteractivities.mca.MailboxCharacterActivitiesJNI;
import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.messagingprivacysettings.mca.MailboxMessagingPrivacySettingsJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.profilesheet.mca.MailboxProfileSheetJNI;
import com.facebook.sharedalbum.mca.MailboxSharedAlbumJNI;
import com.facebook.simplejni.NativeHolder;
import com.facebook.threadsubscriptions.mca.MailboxThreadSubscriptionsJNI;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DT2 implements MailboxCallback {

    /* renamed from: $t */
    public final int f1332$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    @NeverInline
    public DT2(int i, long j, Object obj, Object obj2, Object obj3) {
        this.f1332$t = i;
        this.A01 = obj2;
        this.A00 = j;
        this.A03 = obj;
        this.A02 = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Object objDispatchOJOO;
        long j;
        AbstractC89134Dp abstractC89134Dp;
        int i;
        CEo cEo;
        Cx1 cx1;
        AnonymousClass473 anonymousClass473;
        MutableLiveData mutableLiveData;
        C22G c22g;
        Object obj2;
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i2;
        boolean z;
        C22420AlK c22420AlKA01;
        String str;
        String str2;
        switch (this.f1332$t) {
            case 0:
                objDispatchOJOO = MailboxAccountSyncedFieldsJNI.dispatchOJOO(0, this.A00, obj, C22388Ako.A00(this, 13));
                MailboxObservableImpl mailboxObservableImpl = (MailboxObservableImpl) this.A02;
                AbstractC89134Dp abstractC89134Dp2 = (AbstractC89134Dp) this.A03;
                abstractC89134Dp2.A01((NativeHolder) objDispatchOJOO);
                mailboxObservableImpl.setResult(abstractC89134Dp2);
                return;
            case 1:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i2 = 0;
                z = false;
                c22420AlKA01 = C22420AlK.A01(this, 7);
                str = "MCAMailboxBotThreadContactSync";
                str2 = "UpdateUGCBotContactInfo";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i2, 1, str, str2, c22420AlKA01);
                return;
            case 2:
                objDispatchOJOO = MailboxCharacterActivitiesJNI.dispatchOJOO(0, this.A00, obj, C22388Ako.A00(this, 16));
                MailboxObservableImpl mailboxObservableImpl2 = (MailboxObservableImpl) this.A02;
                AbstractC89134Dp abstractC89134Dp22 = (AbstractC89134Dp) this.A03;
                abstractC89134Dp22.A01((NativeHolder) objDispatchOJOO);
                mailboxObservableImpl2.setResult(abstractC89134Dp22);
                return;
            case 3:
                objDispatchOJOO = MailboxCommunityJNI.dispatchOJOO(0, this.A00, obj, C22388Ako.A00(this, 17));
                MailboxObservableImpl mailboxObservableImpl22 = (MailboxObservableImpl) this.A02;
                AbstractC89134Dp abstractC89134Dp222 = (AbstractC89134Dp) this.A03;
                abstractC89134Dp222.A01((NativeHolder) objDispatchOJOO);
                mailboxObservableImpl22.setResult(abstractC89134Dp222);
                return;
            case 4:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e == null || C18N.A04(ecsA0e) == 0) {
                    return;
                }
                CL7 cl7 = (CL7) AbstractC93744aC.A0h(CL7.A00, ecsA0e.mResultSet.getInteger(0, 1));
                if (cl7 == null) {
                    cl7 = CL7.A03;
                }
                int iOrdinal = cl7.ordinal();
                if (iOrdinal == 0) {
                    Cx1 cx12 = (Cx1) this.A03;
                    C22G c22gA0G = AbstractC22357AkI.A0G(cx12.A03);
                    MutableLiveData mutableLiveData2 = cx12.A01;
                    long j2 = this.A00;
                    C25652C0h c25652C0h = new C25652C0h();
                    c25652C0h.A00 = j2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c22gA0G.A00(mutableLiveData2, c25652C0h);
                    return;
                }
                if (iOrdinal == 1) {
                    cx1 = (Cx1) this.A03;
                    Cxj cxj = (Cxj) C273418w.A0D(cx1.A02);
                    anonymousClass473 = (AnonymousClass473) this.A01;
                    cxj.A00(null, (short) 2);
                    if (ecsA0e.mResultSet.getNullableLong(0, 0) != null) {
                        C22G c22gA0G2 = AbstractC22357AkI.A0G(cx1.A03);
                        mutableLiveData = cx1.A01;
                        Long nullableLong = ecsA0e.mResultSet.getNullableLong(0, 0);
                        String strA16 = AbstractC93734aB.A16(ecsA0e, 0, 2);
                        C25653C0i c25653C0i = new C25653C0i();
                        c25653C0i.A00 = nullableLong;
                        c25653C0i.A01 = strA16;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        obj2 = c25653C0i;
                        c22g = c22gA0G2;
                    }
                    if (cx1.A00 == null) {
                        C4GJ c4gjA0l = AbstractC22359AkK.A0l(anonymousClass473);
                        InterfaceC76223ei interfaceC76223ei = cx1.A00;
                        C24750yX.A0K(interfaceC76223ei, "null cannot be cast to non-null type com.facebook.msys.mca.Mailbox.StoredProcedureChangedListener");
                        AbstractC45281yp.A01(interfaceC76223ei, c4gjA0l);
                        return;
                    }
                    return;
                }
                if (iOrdinal != 2) {
                    throw C18N.A16();
                }
                cx1 = (Cx1) this.A03;
                anonymousClass473 = (AnonymousClass473) this.A01;
                MailboxFeature mailboxFeature = (MailboxFeature) this.A02;
                long j3 = this.A00;
                C22463Am3 c22463Am3A00 = C22463Am3.A00(anonymousClass473, cx1, 32);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22463Am3A00);
                C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new C28276DSw(7, j3, mailboxFeature, mailboxFutureImplA06), false);
                C22G c22gA0G3 = AbstractC22357AkI.A0G(cx1.A03);
                mutableLiveData = cx1.A01;
                obj2 = C25654C0j.A00;
                c22g = c22gA0G3;
                c22g.A00(mutableLiveData, obj2);
                if (cx1.A00 == null) {
                }
                break;
            case 5:
                objDispatchOJOO = MailboxMessagingPrivacySettingsJNI.dispatchOJOO(8, this.A00, obj, C22388Ako.A00(this, 142));
                MailboxObservableImpl mailboxObservableImpl222 = (MailboxObservableImpl) this.A02;
                AbstractC89134Dp abstractC89134Dp2222 = (AbstractC89134Dp) this.A03;
                abstractC89134Dp2222.A01((NativeHolder) objDispatchOJOO);
                mailboxObservableImpl222.setResult(abstractC89134Dp2222);
                return;
            case 6:
                objDispatchOJOO = MailboxMessagingPrivacySettingsJNI.dispatchOJOO(0, this.A00, obj, C22388Ako.A00(this, 143));
                MailboxObservableImpl mailboxObservableImpl2222 = (MailboxObservableImpl) this.A02;
                AbstractC89134Dp abstractC89134Dp22222 = (AbstractC89134Dp) this.A03;
                abstractC89134Dp22222.A01((NativeHolder) objDispatchOJOO);
                mailboxObservableImpl2222.setResult(abstractC89134Dp22222);
                return;
            case 7:
                objDispatchOJOO = MailboxMessagingPrivacySettingsJNI.dispatchOJOO(6, this.A00, obj, C22388Ako.A00(this, 145));
                MailboxObservableImpl mailboxObservableImpl22222 = (MailboxObservableImpl) this.A02;
                AbstractC89134Dp abstractC89134Dp222222 = (AbstractC89134Dp) this.A03;
                abstractC89134Dp222222.A01((NativeHolder) objDispatchOJOO);
                mailboxObservableImpl22222.setResult(abstractC89134Dp222222);
                return;
            case 8:
                objDispatchOJOO = MailboxProfileSheetJNI.dispatchOJOO(0, this.A00, obj, C22388Ako.A00(this, 151));
                MailboxObservableImpl mailboxObservableImpl222222 = (MailboxObservableImpl) this.A02;
                AbstractC89134Dp abstractC89134Dp2222222 = (AbstractC89134Dp) this.A03;
                abstractC89134Dp2222222.A01((NativeHolder) objDispatchOJOO);
                mailboxObservableImpl222222.setResult(abstractC89134Dp2222222);
                return;
            case 9:
                j = this.A00;
                abstractC89134Dp = (AbstractC89134Dp) this.A03;
                CEo cEo2 = new CEo();
                cEo2.A00 = abstractC89134Dp;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                i = 8;
                cEo = cEo2;
                NativeHolder nativeHolder = (NativeHolder) MailboxSharedAlbumJNI.dispatchOJOO(i, j, obj, cEo);
                MailboxObservableImpl mailboxObservableImpl3 = (MailboxObservableImpl) this.A02;
                abstractC89134Dp.A01(nativeHolder);
                mailboxObservableImpl3.setResult(abstractC89134Dp);
                return;
            case 10:
                j = this.A00;
                abstractC89134Dp = (AbstractC89134Dp) this.A03;
                C25822CEn c25822CEn = new C25822CEn();
                c25822CEn.A00 = abstractC89134Dp;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                i = 2;
                cEo = c25822CEn;
                NativeHolder nativeHolder2 = (NativeHolder) MailboxSharedAlbumJNI.dispatchOJOO(i, j, obj, cEo);
                MailboxObservableImpl mailboxObservableImpl32 = (MailboxObservableImpl) this.A02;
                abstractC89134Dp.A01(nativeHolder2);
                mailboxObservableImpl32.setResult(abstractC89134Dp);
                return;
            case 11:
                objDispatchOJOO = MailboxThreadSubscriptionsJNI.dispatchOJOO(0, this.A00, obj, C22388Ako.A00(this, 153));
                MailboxObservableImpl mailboxObservableImpl2222222 = (MailboxObservableImpl) this.A02;
                AbstractC89134Dp abstractC89134Dp22222222 = (AbstractC89134Dp) this.A03;
                abstractC89134Dp22222222.A01((NativeHolder) objDispatchOJOO);
                mailboxObservableImpl2222222.setResult(abstractC89134Dp22222222);
                return;
            default:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i2 = 0;
                z = false;
                c22420AlKA01 = C22420AlK.A01(this, 101);
                str = "MCAMailboxThreadSubscriptions";
                str2 = "MsgrThreadSubsDispatchRemoveMulti";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i2, 1, str, str2, c22420AlKA01);
                return;
        }
    }
}
