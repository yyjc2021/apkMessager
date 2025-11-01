package p000X;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.model.MediaResourceList;
import com.facebook.messaging.sharedalbum.repository.RepositoryHelperKt;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.CzI */
/* loaded from: classes6.dex */
public final class C27647CzI {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;

    private final boolean A00(MediaResourceList mediaResourceList, Function0 function0) {
        Iterator it = mediaResourceList.A00.iterator();
        while (it.hasNext()) {
            long j = ((MediaResource) it.next()).A07;
            C273418w.A0G(this.A02);
            if (j >= EFZ.A00() * 16) {
                function0.invoke();
                return true;
            }
        }
        return false;
    }

    public void A01(Context context, Parcelable parcelable, C0X0 c0x0, ThreadKey threadKey, String str, Function0 function0, Function0 function02) {
        C24750yX.A0G(threadKey, 1);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        C273418w.A0G(this.A03);
        if (C18N.A1X(C1CO.A0A(fbUserSessionA08), 36320811847271291L)) {
            A05(threadKey, new C29744Dxd(context, parcelable, fbUserSessionA08, threadKey, this, str, function0, new C29124DnX(this, fbUserSessionA08, threadKey, c0x0, context, str, 1), function02));
        } else {
            function0.invoke();
        }
    }

    public void A02(Parcelable parcelable, FbUserSession fbUserSession, ThreadKey threadKey, String str, Function0 function0) {
        C27359CtN c27359CtN;
        C112715Pz c112715Pz;
        int i;
        AbstractC93764aE.A13(fbUserSession, threadKey, str);
        C24750yX.A0G(function0, 4);
        if (str.length() != 0) {
            Object objA01 = parcelable;
            if (parcelable != null) {
                InterfaceC76673fl interfaceC76673fl = this.A00.A00.A00;
                Integer num = C1C7.A00;
                C29931Lm c29931Lm = new C29931Lm(interfaceC76673fl, fbUserSession, 83178);
                if (threadKey.A15()) {
                    c27359CtN = (C27359CtN) c29931Lm.get();
                    c112715Pz = (C112715Pz) C273418w.A0D(c27359CtN.A04);
                    i = 13;
                } else {
                    objA01 = AbstractC210049yz.A01(parcelable);
                    if (objA01 == null) {
                        return;
                    }
                    c27359CtN = (C27359CtN) c29931Lm.get();
                    c112715Pz = (C112715Pz) C273418w.A0D(c27359CtN.A04);
                    i = 12;
                }
                RepositoryHelperKt.A07(threadKey, c112715Pz, new HK9(objA01, c27359CtN, function0, str, i));
            }
        }
    }

    public void A03(FbUserSession fbUserSession, ThreadKey threadKey, MediaResourceList mediaResourceList, String str, Function0 function0, Function0 function02) {
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0W(threadKey, str, mediaResourceList);
        AbstractC93754aD.A1M(function0, function02);
        if (str.length() <= 0 || mediaResourceList.A00.isEmpty() || A00(mediaResourceList, function02)) {
            return;
        }
        C27359CtN c27359CtN = (C27359CtN) AbstractC93754aD.A0m(this.A00, fbUserSession, 83178);
        RepositoryHelperKt.A07(threadKey, (C112715Pz) C273418w.A0D(c27359CtN.A04), new C29724DxH(mediaResourceList, c27359CtN, str, function0));
    }

    public void A04(FbUserSession fbUserSession, ThreadKey threadKey, MediaResourceList mediaResourceList, Function0 function0, long j) {
        AbstractC93754aD.A1L(fbUserSession, mediaResourceList);
        if (mediaResourceList.A00.isEmpty() || A00(mediaResourceList, function0)) {
            return;
        }
        C27358CtM c27358CtM = (C27358CtM) AbstractC93754aD.A0m(this.A00, fbUserSession, 83177);
        RepositoryHelperKt.A07(threadKey, (C112715Pz) C273418w.A0D(c27358CtM.A04), new C29715Dx8(1, j, mediaResourceList, c27358CtM));
    }

    public void A05(ThreadKey threadKey, Function1 function1) {
        C24750yX.A0G(threadKey, 0);
        FbUserSession fbUserSession = C19p.A07;
        C27358CtM c27358CtM = (C27358CtM) AbstractC165617oR.A0m(this.A00, C273418w.A04(this.A07), 83177);
        RepositoryHelperKt.A07(threadKey, (C112715Pz) C273418w.A0D(c27358CtM.A04), new C22538AnI(39, C22540AnK.A01(function1, 32), c27358CtM));
    }
}
