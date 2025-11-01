package p000X;

import android.view.View;
import com.facebook.messaging.montage.forked.model.viewer.PollVoteResults;
import com.facebook.messaging.montage.forked.model.viewer.ViewerPollVoteInfo;
import com.facebook.messaging.montage.forked.model.viewer.ViewerPollVoteResult;
import com.facebook.resources.p103ui.FbAutoFitTextView;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.TDe, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58401TDe {
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public final C58540TMl A03;
    public final List A04;
    public final boolean A05;
    public final /* synthetic */ TCy A06;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C58401TDe(C58462jc c58462jc, ViewerPollVoteInfo viewerPollVoteInfo, TCy tCy, C58540TMl c58540TMl, InterfaceC36408HRi interfaceC36408HRi, String str, boolean z) {
        boolean z2;
        boolean z3;
        int iIntValue;
        this.A06 = tCy;
        if (str.equals(ECE.A00(8)) || str.equals(ECE.A00(129))) {
            z2 = true;
        } else {
            z2 = false;
            if (str.equals("TWO_OPTION_COMBINED_V2")) {
            }
        }
        Preconditions.checkState(z2, AbstractC10760Rg.A0Z("Unsupported style: ", str));
        ImmutableList immutableListA1K = c58462jc.A1K(-892168674, 333599975);
        this.A03 = c58540TMl;
        String str2 = viewerPollVoteInfo.A03;
        C24750yX.A0G(str2, 0);
        PollVoteResults pollVoteResults = (PollVoteResults) c58540TMl.A08.get(str2);
        ImmutableList immutableList = (pollVoteResults == null ? new PollVoteResults(ImmutableList.m410of(), "", 0L) : pollVoteResults).A01;
        int iA00 = AbstractC34428GQz.A00(immutableList);
        C24750yX.A0G(immutableList, 0);
        HashMap mapA0w = AnonymousClass001.A0w();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            ViewerPollVoteResult viewerPollVoteResult = (ViewerPollVoteResult) c4ggA0e.next();
            mapA0w.put(Integer.valueOf(viewerPollVoteResult.A00), Integer.valueOf(viewerPollVoteResult.A01));
        }
        TVv tVv = tCy.A03;
        int[] iArr = TVv.A0U;
        String str3 = ((User) tVv.A0A.get()).A17;
        C24750yX.A0G(str3, 1);
        boolean zEquals = str3.equals(interfaceC36408HRi.AaJ());
        this.A05 = zEquals;
        int i = viewerPollVoteInfo.A01;
        boolean zA1W = AbstractC165627oS.A1W(i, -1);
        this.A01 = zA1W;
        boolean z4 = zEquals && !(tVv.A0Q && z);
        if (zA1W || z4) {
            z3 = iA00 > 0;
        }
        this.A02 = z3;
        this.A00 = !zEquals ? zA1W : iA00 != 0;
        this.A04 = AnonymousClass001.A0t();
        int size = mapA0w.size();
        int i2 = -1;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Number number = (Number) AbstractC50863Ofy.A0o(mapA0w, i4);
            if (number != null && (iIntValue = number.intValue()) > i3) {
                i2 = i4;
                i3 = iIntValue;
            }
        }
        int i5 = 100;
        for (int i6 = 0; i6 < immutableListA1K.size(); i6++) {
            HT4 ht4 = (HT4) immutableListA1K.get(i6);
            int iA01 = (int) (((mapA0w.containsKey(Integer.valueOf(i6)) ? AnonymousClass001.A01(AbstractC50863Ofy.A0o(mapA0w, i6)) : 0) * 100.0f) / iA00);
            List list = this.A04;
            String strA0k = ht4.A0k();
            Preconditions.checkNotNull(strA0k);
            View view = (View) tVv.A0M.get(i6);
            FbAutoFitTextView fbAutoFitTextView = (FbAutoFitTextView) tVv.A0N.get(i6);
            FbAutoFitTextView fbAutoFitTextView2 = (FbAutoFitTextView) tVv.A0L.get(i6);
            View view2 = (View) tVv.A0K.get(i6);
            int i7 = iA01;
            if (i6 == ECF.A06(immutableListA1K)) {
                i7 = i5;
            }
            list.add(new TFK(view, view2, this, fbAutoFitTextView, fbAutoFitTextView2, strA0k, i6, i, i7, AnonymousClass001.A1P(i6, i2), this.A05));
            i5 -= iA01;
        }
    }
}
