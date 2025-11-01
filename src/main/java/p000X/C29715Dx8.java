package p000X;

import android.os.Parcelable;
import com.facebook.messaging.sharedalbum.model.MediaResourceList;
import com.facebook.messaging.sharedalbum.repository.C0176x8b4f0aeb;
import com.facebook.messaging.sharedalbum.repository.RepositoryHelperKt;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dx8, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29715Dx8 extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1533$t;
    public final long A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29715Dx8(int i, long j, Object obj, Object obj2) {
        super(1);
        this.f1533$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int i = this.f1533$t;
        long jLongValue = ((Number) obj).longValue();
        if (i != 0) {
            MediaResourceList mediaResourceList = (MediaResourceList) this.A01;
            C27358CtM c27358CtM = (C27358CtM) this.A02;
            C27358CtM.A00(c27358CtM, RepositoryHelperKt.A04(mediaResourceList, (C183888l0) C273418w.A0D(c27358CtM.A05), null), jLongValue, this.A00, 0L);
        } else {
            AbstractC42681u7.A02(null, null, new C0176x8b4f0aeb((Parcelable) this.A01, (C27358CtM) this.A02, null, jLongValue, this.A00, 0L), AbstractC93754aD.A10(), 3);
        }
        return C0Es.A00;
    }
}
