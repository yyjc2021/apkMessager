package p000X;

import com.facebook.xapp.messaging.threadview.model.writewithai.WriteWithAiMetadata;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.5W5, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5W5 implements InterfaceC162967jg {
    @Override // p000X.InterfaceC162967jg
    public List AoV(InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        ArrayList arrayList = new ArrayList();
        WriteWithAiMetadata writeWithAiMetadata = (WriteWithAiMetadata) interfaceC164647mX.B09(C5W6.A00);
        if (writeWithAiMetadata != null && writeWithAiMetadata.A00 && (interfaceC164647mX instanceof C5W2)) {
            arrayList.add(FNB.A0j);
        }
        return arrayList;
    }
}
