package p000X;

import com.facebook.messaging.model.business.MessageSuggestedReply;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.JVo */
/* loaded from: classes8.dex */
public final class C40862JVo {
    public final /* synthetic */ C135106Vg A00;

    public C40862JVo(C135106Vg c135106Vg) {
        this.A00 = c135106Vg;
    }

    public void A00(MessageSuggestedReply messageSuggestedReply) {
        int iIndexOf;
        C135106Vg c135106Vg = this.A00;
        if (c135106Vg.A05 != null) {
            C157737aX c157737aX = (C157737aX) C273418w.A0D(c135106Vg.A0F);
            String strA00 = messageSuggestedReply.A00();
            C24750yX.A0C(strA00);
            ThreadKey threadKey = c135106Vg.A05;
            C24750yX.A0F(threadKey);
            long j = threadKey.A05;
            ThreadKey threadKey2 = c135106Vg.A05;
            C24750yX.A0F(threadKey2);
            long j2 = threadKey2.A02;
            String str = messageSuggestedReply.A02;
            C24750yX.A0C(str);
            C157737aX.A00(c157737aX, strA00, "confirm", str, null, j, j2);
        }
        ArrayList arrayList = c135106Vg.A0J;
        arrayList.remove(messageSuggestedReply);
        C135116Vh c135116Vh = c135106Vg.A0I;
        List list = c135116Vh.A02;
        if (list != null && (iIndexOf = list.indexOf(messageSuggestedReply)) >= 0) {
            c135116Vh.A09(iIndexOf);
            List list2 = c135116Vh.A02;
            Preconditions.checkNotNull(list2);
            list2.remove(messageSuggestedReply);
        }
        c135106Vg.A0K.add(messageSuggestedReply);
        if (arrayList.isEmpty()) {
            C135106Vg.A02(c135106Vg, AbstractC93734aB.A0y(messageSuggestedReply));
        }
        C135776Ye c135776Ye = c135106Vg.A06;
        if (c135776Ye != null) {
            c135776Ye.A00.A0C.BQW(messageSuggestedReply);
        }
    }
}
