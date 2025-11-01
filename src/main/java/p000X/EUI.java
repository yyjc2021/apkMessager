package p000X;

import com.facebook.assistant.stella.ipc.common.model.StellaContact;
import com.facebook.assistant.stella.ipc.common.model.StellaContacts;

/* loaded from: classes7.dex */
public final class EUI extends StellaContacts {
    public final /* synthetic */ EUK A00;

    public EUI(EUK euk) {
        this.A00 = euk;
        this.contacts = (StellaContact[]) euk.A01.toArray(new StellaContact[0]);
    }
}
