package p000X;

import com.facebook.rsys.netobject.gen.NetObjectSession;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes8.dex */
public final class JY6 {
    public static final String A05;
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public NetObjectSession A04;

    static {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("\n      {\n      \"id\": ");
        Integer num = C0RG.A01;
        sbA0k.append(num.intValue() != 0 ? 2 : 1);
        sbA0k.append(",\n       \"name\": \"");
        sbA0k.append("carousel_item");
        sbA0k.append("\",\n       \"accessMode\" : \"Owner\",\n       \"fields\": [\n          {\n          \"id\": ");
        sbA0k.append(AbstractC22358AkJ.A1Z(C0RG.A00.intValue()) ? 1 : 0);
        sbA0k.append(",\n          \"name\": \"id\", \n          \"type\": \"Int32\"\n          },\n          {\n          \"id\": ");
        sbA0k.append(AbstractC22358AkJ.A1Z(num.intValue()) ? 1 : 0);
        A05 = AnonymousClass001.A0e(",\n          \"name\": \"type\", \n          \"type\": \"Int32\"\n          }\n       ]\n    }\n    ", sbA0k);
    }

    @NeverInline
    public final String A00() {
        String ownerId = this.A04.getOwnerId(this.A03);
        return ownerId == null ? "" : ownerId;
    }

    public final void A01() {
        NetObjectSession netObjectSession = this.A04;
        long j = this.A03;
        this.A00 = netObjectSession.getIntValue(j, AbstractC22358AkJ.A1Z(C0RG.A00.intValue()) ? 1 : 0);
        this.A01 = netObjectSession.getIntValue(j, AbstractC22358AkJ.A1Z(C0RG.A01.intValue()) ? 1 : 0);
        netObjectSession.canUpdate(j);
    }
}
