package p000X;

import com.facebook.pando.TreeJNI;
import java.util.Map;

/* renamed from: X.KJh */
/* loaded from: classes8.dex */
public final class C42734KJh implements InterfaceC44371KvZ {
    public final /* synthetic */ C36713Hc1 A00;
    public final /* synthetic */ String A01;

    public C42734KJh(C36713Hc1 c36713Hc1, String str) {
        this.A00 = c36713Hc1;
        this.A01 = str;
    }

    @Override // p000X.InterfaceC44371KvZ
    public void BwJ(int i, Map map) {
        Object obj = map.get(this.A01);
        if (obj instanceof TreeJNI) {
            ((TreeJNI) obj).maybeUpdateActiveFields();
        }
    }
}
