package p000X;

import android.net.Uri;
import kotlin.jvm.functions.Function1;

/* renamed from: X.5LM, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5LM extends C0RQ implements Function1 {
    public static final C5LM A00 = new C5LM();

    public C5LM() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str = (String) obj;
        C24750yX.A0G(str, 0);
        Uri uri = Uri.parse(str);
        C24750yX.A0C(uri);
        return uri;
    }
}
