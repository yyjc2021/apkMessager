package p000X;

import java.util.Calendar;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public abstract class JB3 {
    public long A00;
    public InterfaceC44211Kst A01;
    public String A02;
    public Map A03;
    public boolean A04;

    public final void A01(String str, Object... objArr) {
        InterfaceC44211Kst interfaceC44211Kst = this.A01;
        if (interfaceC44211Kst != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(AbstractC93724aA.A00(396));
            Locale locale = Locale.US;
            sbA0k.append(String.format(locale, str, objArr));
            sbA0k.append('\n');
            sbA0k.append("session ID: ");
            String upperCase = this.A02;
            if (upperCase == null) {
                upperCase = UUID.randomUUID().toString().toUpperCase(locale);
                this.A02 = upperCase;
            }
            sbA0k.append(upperCase);
            sbA0k.append('\n');
            sbA0k.append("time spent: ");
            sbA0k.append(TimeUnit.MILLISECONDS.toSeconds(this.A00 > 0 ? Calendar.getInstance().getTimeInMillis() - this.A00 : 0L));
            sbA0k.append(AbstractC93724aA.A00(220));
            sbA0k.append('\n');
            sbA0k.append("params: ");
            interfaceC44211Kst.Beq(EnumC39814IvL.DEBUG, AbstractC93724aA.A00(587), AnonymousClass001.A0b(this.A03, sbA0k), null);
        }
    }

    public void A02(Throwable th) {
        A01("onScreenError: error=\"%s\"", th instanceof J00 ? "MappingException" : AnonymousClass001.A0X(th));
    }

    public void A03() {
        A01("onScreenHidden", new Object[0]);
        this.A03.clear();
        this.A02 = null;
        this.A00 = 0L;
        this.A04 = false;
    }

    public void A04() {
        A01("onScreenShown", C18N.A1Z());
        this.A00 = Calendar.getInstance().getTimeInMillis();
    }
}
