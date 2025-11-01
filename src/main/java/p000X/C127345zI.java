package p000X;

import java.io.IOException;
import java.util.Map;

/* renamed from: X.5zI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C127345zI extends OlL {
    public final Map headerFields;
    public final byte[] responseBody;
    public final int responseCode;
    public final String responseMessage;

    public C127345zI(C6OB c6ob, IOException iOException, String str, Map map, byte[] bArr, int i) {
        super(c6ob, iOException, AbstractC10760Rg.A0V("Response code: ", i), 2004, 1);
        this.responseCode = i;
        this.responseMessage = str;
        this.headerFields = map;
        this.responseBody = bArr;
    }
}
