package p000X;

import android.os.Parcelable;
import com.facebook.fbtrace.FbTraceNode;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.service.model.SendMessageParams;

/* renamed from: X.EYq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30631EYq extends C4CG {
    public final /* synthetic */ Message A00;
    public final /* synthetic */ C5QQ A01;
    public final /* synthetic */ SendMessageParams A02;

    public C30631EYq(Message message, C5QQ c5qq, SendMessageParams sendMessageParams) {
        this.A01 = c5qq;
        this.A02 = sendMessageParams;
        this.A00 = message;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) throws Throwable {
        if (this.A02.A04 != null) {
            this.A01.A0F.get();
            Parcelable.Creator creator = FbTraceNode.CREATOR;
        }
        C5QQ.A0A(this.A00, this.A01);
    }

    @Override // p000X.C45I
    public void A03(Throwable th) throws Throwable {
        if (this.A02.A04 != null) {
            this.A01.A0F.get();
            Parcelable.Creator creator = FbTraceNode.CREATOR;
        }
        C5QQ.A0C(this.A00, this.A01, th);
    }
}
