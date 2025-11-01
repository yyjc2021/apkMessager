package p000X;

import android.os.Bundle;
import android.widget.TextView;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.K5q, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42388K5q implements InterfaceC76603fc {
    @Override // p000X.InterfaceC76603fc
    public /* bridge */ /* synthetic */ void ANs(Bundle bundle, Object obj) {
        String string;
        TextView textView = (TextView) obj;
        C24750yX.A0I(textView, bundle);
        CharSequence text = textView.getText();
        if (text == null || (string = text.toString()) == null) {
            string = StrictModeDI.empty;
        }
        bundle.putString("textview_text", string);
    }

    @Override // p000X.InterfaceC76603fc
    public Class AYO() {
        return TextView.class;
    }
}
