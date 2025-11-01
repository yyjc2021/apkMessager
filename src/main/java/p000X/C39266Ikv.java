package p000X;

import android.content.Intent;
import android.view.View;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.widget.text.textwithentitiesview.TextWithEntitiesView;

/* renamed from: X.Ikv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39266Ikv extends AbstractC37169Hjn {
    public final String A00;
    public final /* synthetic */ TextWithEntitiesView A01;

    public C39266Ikv(TextWithEntitiesView textWithEntitiesView, String str) {
        this.A01 = textWithEntitiesView;
        this.A00 = str;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Intent data = AbstractC93734aB.A0C().setData(C0C4.A04(this.A00));
        TextWithEntitiesView textWithEntitiesView = this.A01;
        CallerContext callerContext = TextWithEntitiesView.A07;
        AbstractC36436HSr.A11(data, textWithEntitiesView, AbstractC36435HSq.A10(textWithEntitiesView.A02).A02());
    }
}
