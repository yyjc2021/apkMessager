package p000X;

import com.facebook.xapp.messaging.threadview.model.doc.Doc;
import kotlin.jvm.functions.Function1;

/* renamed from: X.7gJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C160937gJ extends C0RQ implements Function1 {
    public static final C160937gJ A00 = new C160937gJ();

    public C160937gJ() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Doc doc = (Doc) obj;
        C24750yX.A0G(doc, 0);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("contentUri=");
        return AnonymousClass001.A0b(doc.A02, sbA0k);
    }
}
