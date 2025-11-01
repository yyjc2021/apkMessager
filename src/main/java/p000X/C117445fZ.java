package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.stash.core.Stash;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.5fZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C117445fZ implements C4H3 {
    public Stash A00;
    public Map A01;
    public final FbUserSession A02;
    public final Object A05 = new Object();
    public final C0M4 A04 = new C271818c(67578);
    public final C0M4 A03 = new C271818c(65727);

    public C117445fZ(FbUserSession fbUserSession) {
        ((C29561Jx) C272118f.A01(67657)).A00(this);
        this.A02 = fbUserSession;
        this.A01 = new HashMap();
    }

    public static void A00(C117445fZ c117445fZ) {
        C0NH c0nhA0I;
        String str;
        Stash stashA0C;
        Stash stash = c117445fZ.A00;
        if (stash == null) {
            synchronized (c117445fZ.A05) {
                if (c117445fZ.A00 == null) {
                    try {
                        stashA0C = ((C50722Lj) c117445fZ.A04.get()).A0C(c117445fZ.A02, 1413991895);
                    } catch (Exception e) {
                        C18N.A0I(c117445fZ.A03).softReport("Failed to initialize Stash for MessageTwoPhaseUpdateCache", e);
                        stashA0C = null;
                    }
                    c117445fZ.A00 = stashA0C;
                }
            }
            stash = c117445fZ.A00;
            if (stash == null) {
                return;
            }
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            synchronized (c117445fZ) {
                objectOutputStream.writeObject(c117445fZ.A01);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (byteArray != null) {
                try {
                    stash.write("message_two_phase_update_cache_key", byteArray);
                } catch (IOException e2) {
                    e = e2;
                    c0nhA0I = C18N.A0I(c117445fZ.A03);
                    str = "Failed to write data to stash";
                    c0nhA0I.softReport(str, e);
                }
            }
        } catch (Exception e3) {
            e = e3;
            c0nhA0I = C18N.A0I(c117445fZ.A03);
            str = "Failed to initialize DiskCache for MessageTwoPhaseUpdateCache";
        }
    }

    @Override // p000X.C4H3
    public void AG0() {
        synchronized (this) {
            this.A01.clear();
        }
        Stash stash = this.A00;
        if (stash != null) {
            stash.removeAll();
        }
    }
}
