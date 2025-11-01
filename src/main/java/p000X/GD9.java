package p000X;

import com.facebook.messaging.integrity.frx.model.FRXEvidencePrompt;
import com.facebook.messaging.integrity.frx.model.ProactiveWarningParams;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes7.dex */
public final class GD9 {
    public EnumC113335Tj A00;
    public FRXEvidencePrompt A01;
    public ProactiveWarningParams A02;
    public Message A03;
    public ThreadKey A04;
    public ThreadSummary A05;
    public MigColorScheme A06;
    public UserKey A07;
    public EnumC113315Th A08;
    public Integer A09;
    public String A0A;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public Set A0C = AnonymousClass001.A0x();
    public String A0B = "";

    public /* bridge */ /* synthetic */ void A00(MigColorScheme migColorScheme) {
        this.A06 = migColorScheme;
        C2N6.A07(migColorScheme, "colorScheme");
    }

    public void A01(Integer num) {
        this.A09 = num;
        C2N6.A07(num, "fRXType");
        if (this.A0C.contains("fRXType")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A0C);
        this.A0C = hashSetA0y;
        hashSetA0y.add("fRXType");
    }
}
