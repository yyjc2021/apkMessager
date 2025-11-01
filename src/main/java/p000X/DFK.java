package p000X;

import android.content.Context;
import android.text.TextUtils;
import android.text.method.KeyListener;
import android.view.View;
import android.widget.TextView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;
import com.facebook.primitive.textinput.TextInputView;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class DFK implements View.OnFocusChangeListener {

    /* renamed from: $t */
    public final int f1191$t;
    public final Object A00;

    @NeverInline
    public DFK(Object obj, int i) {
        this.f1191$t = i;
        this.A00 = obj;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        switch (this.f1191$t) {
            case 0:
                if (z) {
                    C27612Cya c27612Cya = (C27612Cya) this.A00;
                    C22470AmA c22470AmAA0Y = AbstractC22357AkI.A0Y(c27612Cya.A05);
                    SharedAlbumArgs sharedAlbumArgs = c27612Cya.A08;
                    ThreadKey threadKey = sharedAlbumArgs.A01;
                    long j = sharedAlbumArgs.A00;
                    C24750yX.A0G(threadKey, 0);
                    C22470AmA.A05(EnumC26024CNy.ALBUM_RENAME_DIALOG, threadKey, c22470AmAA0Y, "text_input_title", "click", null, j);
                    return;
                }
                return;
            case 1:
                if (view instanceof TextInputView) {
                    if (!z) {
                        TextInputView textInputView = (TextInputView) view;
                        if (textInputView.getEllipsize() == null && AbstractC22922Atu.A00.A04(textInputView) && C22895AtT.A03(textInputView)) {
                            C22895AtT.A00(TextUtils.TruncateAt.END, (C36894Hf4) this.A00, textInputView);
                            return;
                        }
                        return;
                    }
                    TextView textView = (TextView) view;
                    C36894Hf4 c36894Hf4 = (C36894Hf4) this.A00;
                    C24750yX.A0G(textView, 0);
                    KeyListener keyListener = c36894Hf4.A00;
                    if (keyListener == null) {
                        C22899AtX c22899AtX = c36894Hf4.A03;
                        if (c22899AtX == null) {
                            throw AnonymousClass001.A0O();
                        }
                        keyListener = c22899AtX.A0H;
                    }
                    if (textView.getKeyListener() == keyListener && textView.getEllipsize() == null) {
                        return;
                    }
                    textView.setKeyListener(keyListener);
                    textView.setEllipsize(null);
                    textView.getExtendedPaddingTop();
                    textView.getViewTreeObserver().addOnPreDrawListener(new K13(textView, 1));
                    return;
                }
                return;
            case 2:
                if (z) {
                    AbstractC22359AkK.A1A(view, AbstractC22361AkM.A07((Context) this.A00));
                    return;
                }
                return;
            default:
                C22893AtQ c22893AtQ = (C22893AtQ) this.A00;
                Function0 function0 = z ? c22893AtQ.A0O : c22893AtQ.A0P;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
        }
    }
}
