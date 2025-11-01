package p000X;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.selectmessages.SelectMessagesFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.EOx, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30470EOx extends AbstractC89334Eq {
    public int A00 = -1;
    public final /* synthetic */ C33782Fvd A01;
    public final /* synthetic */ G0K A02;

    public C30470EOx(C33782Fvd c33782Fvd, G0K g0k) {
        this.A01 = c33782Fvd;
        this.A02 = g0k;
    }

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        int iA1r;
        String str;
        C24750yX.A0G(recyclerView, 0);
        if (!AbstractC22354AkF.A1Z(recyclerView) && recyclerView.computeVerticalScrollRange() > recyclerView.getHeight()) {
            SelectMessagesFragment selectMessagesFragment = this.A01.A00;
            F0h f0h = selectMessagesFragment.A03;
            if (f0h == null) {
                str = "presenter";
            } else {
                FbUserSession fbUserSession = selectMessagesFragment.A00;
                if (fbUserSession == null) {
                    str = "fbUserSession";
                } else {
                    FRXParams fRXParams = f0h.A01;
                    if (fRXParams != null) {
                        C135286Vy c135286Vy = (C135286Vy) AbstractC93744aC.A0f(f0h.A00, 83189);
                        ThreadKey threadKey = fRXParams.A04;
                        EnumC113335Tj enumC113335Tj = fRXParams.A00;
                        C24750yX.A0C(enumC113335Tj);
                        String str2 = f0h.A07;
                        long size = f0h.A09.size();
                        EnumC113315Th enumC113315Th = fRXParams.A09;
                        C24750yX.A0C(enumC113315Th);
                        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "frx_messenger_feedback_select_messages_scrolled_to_top");
                        if (c62112rgA0A.isSampled() && threadKey != null) {
                            C135286Vy.A01(c62112rgA0A, fbUserSession, c135286Vy);
                            c62112rgA0A.A6X("selected_message_count", Long.valueOf(size));
                            AbstractC34432GRn.A03(c62112rgA0A, fbUserSession, enumC113335Tj, threadKey);
                            C135286Vy.A03(c62112rgA0A, fbUserSession, threadKey, enumC113315Th, str2);
                        }
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        AbstractC882949k abstractC882949k = recyclerView.A0K;
        if (!(abstractC882949k instanceof LinearLayoutManager) || this.A00 == (iA1r = ((LinearLayoutManager) abstractC882949k).A1r())) {
            return;
        }
        this.A00 = iA1r;
        this.A02.A00.put("key_last_visible_item_position", Integer.valueOf(iA1r));
    }
}
