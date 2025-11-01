package p000X;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes9.dex */
public final class O5Y implements InterfaceC50853OfP {
    public static final DateFormat A00;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        A00 = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    @Override // p000X.InterfaceC60119U8w
    public /* bridge */ /* synthetic */ void AQp(Object obj, Object obj2) {
        ((OXF) obj2).A5C(A00.format((Date) obj));
    }
}
