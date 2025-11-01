package p000X;

import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.rapidreporting.model.Tag;
import com.facebook.widget.FlowLayout;
import java.util.List;

/* renamed from: X.Hnb */
/* loaded from: classes8.dex */
public final class C37324Hnb extends LinearLayout {
    public LinearLayout A00;
    public TextView A01;
    public FlowLayout A02;
    public List A03;
    public boolean A04;

    public void A00(Tag tag) {
        tag.A0B = false;
        C4GG c4ggA0p = AbstractC36437HSs.A0p(tag.A08);
        while (c4ggA0p.hasNext()) {
            A00((Tag) c4ggA0p.next());
        }
    }
}
