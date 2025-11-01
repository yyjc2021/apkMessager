package p000X;

import com.facebook.xapp.messaging.composer.text.event.InsertTextEvent;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.7VS, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7VS {
    @NeverInline
    public static final InsertTextEvent A00(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        InsertTextEvent insertTextEvent = new InsertTextEvent();
        insertTextEvent.A00 = charSequence;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return insertTextEvent;
    }
}
