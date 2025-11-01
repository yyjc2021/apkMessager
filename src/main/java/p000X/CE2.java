package p000X;

import android.content.Intent;
import android.net.Uri;
import android.view.View;

/* loaded from: classes6.dex */
public final class CE2 extends C23029Avi {
    public String A00;

    @Override // p000X.C23029Avi, android.text.style.ClickableSpan
    public void onClick(View view) {
        C24750yX.A0G(view, 0);
        super.onClick(view);
        AbstractC10200Or.A0B(view.getContext(), new Intent(ECE.A00(4), Uri.parse(AbstractC10760Rg.A0Z("tel:", this.A00))));
    }
}
