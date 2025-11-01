package p000X;

import java.util.AbstractCollection;

/* renamed from: X.Kzv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public interface InterfaceC44636Kzv {
    static void A00(InterfaceC44583Kz3 interfaceC44583Kz3, AbstractCollection abstractCollection) {
        String strDDh;
        if (interfaceC44583Kz3.Cgu().BZc() || (strDDh = interfaceC44583Kz3.Cgu().DDh()) == null) {
            return;
        }
        abstractCollection.add(strDDh);
    }

    boolean AC8();

    int BUN();

    boolean BZc();

    long Bhz();

    Number Bmv();

    String DDh();
}
