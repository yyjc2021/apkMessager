package p000X;

import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Hjd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public class C37159Hjd extends SpannableStringBuilder {
    public Drawable A00;
    public View A01;
    public final C42111Jve A02;
    public final Set A03;

    public C37159Hjd(CharSequence charSequence) {
        super(charSequence);
        this.A03 = AnonymousClass001.A0x();
        this.A02 = new C42111Jve(this);
    }

    public void A00() {
        Iterator it = this.A03.iterator();
        while (it.hasNext()) {
            Function0 function0 = ((C37190Hk8) it.next()).A05;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public void A01() {
        for (C37190Hk8 c37190Hk8 : this.A03) {
            if (c37190Hk8 != null) {
                C1075053c.A01().Cmq(c37190Hk8.A03);
            }
        }
    }

    public void A02(View view) {
        if (this.A01 != null) {
            this.A01 = null;
        }
        if (this.A00 != null) {
            this.A00 = null;
        }
        this.A01 = view;
        A00();
    }

    public C37159Hjd() {
        this.A03 = AnonymousClass001.A0x();
        this.A02 = new C42111Jve(this);
    }
}
