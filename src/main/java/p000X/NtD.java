package p000X;

import java.util.List;

/* loaded from: classes9.dex */
public final class NtD implements OU2 {
    public int A00;

    @Override // p000X.OU2
    public List Ciz(List list) {
        int size = list.size();
        int i = this.A00;
        if (size <= i) {
            return list;
        }
        throw AbstractC10760Rg.A05("Token count exceeds limit of ", ", allowed by the model", i);
    }
}
