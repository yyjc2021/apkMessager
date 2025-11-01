package p000X;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final class S83 extends AbstractC56363S3h {
    public boolean A00;
    public final MutableState A01;

    public S83(Context context) {
        super(context);
        this.A01 = AbstractC58634Ta7.A03(null);
    }

    public final void A08(Function2 function2) {
        this.A00 = true;
        this.A01.D60(function2);
        if (isAttachedToWindow()) {
            if (this.A02 == null && !isAttachedToWindow()) {
                throw AnonymousClass001.A0P("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
            }
            AbstractC56363S3h.A01(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return AnonymousClass001.A0Y(this);
    }
}
