package p000X;

import com.encryptedbackups.statemanager.model.AddDeviceException;
import com.encryptedbackups.statemanager.model.CreateVirtualDeviceException;
import com.encryptedbackups.statemanager.model.WrongRecoveryCodeException;
import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.simplejni.NativeHolder;

/* renamed from: X.AmW */
/* loaded from: classes6.dex */
public final class C22492AmW implements MailboxCallback {

    /* renamed from: $t */
    public final int f948$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C22492AmW(int i, Object obj, Object obj2, Object obj3) {
        this.f948$t = i;
        this.A01 = obj2;
        this.A02 = obj;
        this.A00 = obj3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        C22I c22i;
        Exception wrongRecoveryCodeException;
        Object obj2;
        Object objA00;
        switch (this.f948$t) {
            case 0:
                C3K0 c3k0 = (C3K0) this.A01;
                c3k0.A02.markerPoint(1021646192, c3k0.A01, "eb_manager_add_device_end");
                if (C24750yX.areEqual(obj, AbstractC93734aB.A10())) {
                    ((C22B) this.A02).A02.CWP(C21n.A04);
                    c22i = (C22I) this.A00;
                    obj2 = EnumC25930CKc.A02;
                    objA00 = new C93844aN(obj2);
                    c22i.A05(objA00);
                    break;
                } else {
                    if (C24750yX.areEqual(obj, AbstractC22354AkF.A0r())) {
                        c22i = (C22I) this.A00;
                        wrongRecoveryCodeException = new AddDeviceException();
                    } else if (C24750yX.areEqual(obj, -2)) {
                        c22i = (C22I) this.A00;
                        wrongRecoveryCodeException = new WrongRecoveryCodeException();
                    }
                    objA00 = C23227AzL.A00(wrongRecoveryCodeException);
                    c22i.A05(objA00);
                }
                break;
            case 1:
                C3K0 c3k02 = (C3K0) this.A01;
                c3k02.A02.markerPoint(1021647318, c3k02.A01, "eb_manager_create_virtual_device_end");
                if (((Boolean) obj).booleanValue()) {
                    ((C22B) this.A02).A02.CWP(C21n.A04);
                    c22i = (C22I) this.A00;
                    obj2 = EnumC25931CKd.A02;
                    objA00 = new C93844aN(obj2);
                    c22i.A05(objA00);
                    break;
                } else {
                    C18960nH.A0E("EncryptedBackupsManagerApi", "EncryptedBackups createVirtualDevice fails.");
                    c22i = (C22I) this.A00;
                    wrongRecoveryCodeException = new CreateVirtualDeviceException();
                    objA00 = C23227AzL.A00(wrongRecoveryCodeException);
                    c22i.A05(objA00);
                }
            case 2:
                C22E c22e = (C22E) this.A02;
                int[] iArr = (int[]) this.A01;
                C22E.A06(c22e, "FETCH_BACKUP_STATUS_READ_CLIENT_STATE_END", iArr);
                C21n c21n = ((Boolean) obj).booleanValue() ? C21n.A04 : C21n.A03;
                C22I c22i2 = (C22I) this.A00;
                C22E.A05(c22e, "backup_state", c21n.name(), iArr);
                c22e.A00.A08 = true;
                c22i2.A05(c21n);
                break;
            default:
                NativeHolder nativeHolder = (NativeHolder) MailboxCommunityJNI.dispatchOOO(4, obj, C22388Ako.A00(this, 19));
                MailboxObservableImpl mailboxObservableImpl = (MailboxObservableImpl) this.A01;
                AbstractC89134Dp abstractC89134Dp = (AbstractC89134Dp) this.A02;
                abstractC89134Dp.A01(nativeHolder);
                mailboxObservableImpl.setResult(abstractC89134Dp);
                break;
        }
    }
}
