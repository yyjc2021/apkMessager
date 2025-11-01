package p000X;

import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.user.model.User;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class DWC implements InterfaceC76023eN {
    public NotePrompt A00;

    @Override // p000X.InterfaceC76023eN
    public ListenableFuture ATr(String str) {
        Object next;
        String str2;
        User user;
        PicSquare picSquareA04;
        PicSquareUrlWithSize picSquareUrlWithSizeA00;
        C24750yX.A0G(str, 0);
        NotePrompt notePrompt = this.A00;
        List list = notePrompt.A09;
        if (list == null) {
            list = C17700kr.A00;
        }
        NotePromptResponse notePromptResponse = notePrompt.A04;
        if (notePromptResponse != null) {
            AbstractC12100Xa.A0f(notePromptResponse, list);
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C24750yX.areEqual(((NotePromptResponse) next).A03.A17, str)) {
                break;
            }
        }
        NotePromptResponse notePromptResponse2 = (NotePromptResponse) next;
        if (notePromptResponse2 == null || (user = notePromptResponse2.A03) == null || (picSquareA04 = user.A04()) == null || (picSquareUrlWithSizeA00 = picSquareA04.A00(50)) == null || (str2 = picSquareUrlWithSizeA00.url) == null) {
            str2 = "";
        }
        ListenableFuture listenableFutureA09 = C1E6.A09(C0C4.A04(str2));
        C24750yX.A0C(listenableFutureA09);
        return listenableFutureA09;
    }
}
