package p000X;

import android.content.Context;
import android.content.res.Resources;
import java.util.Formatter;
import java.util.List;
import java.util.Locale;

/* renamed from: X.2aQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C53762aQ {
    public final Context A00;
    public final InterfaceC12750aj A01;

    public C53762aQ(Context context, InterfaceC12750aj interfaceC12750aj) {
        C24750yX.A0G(interfaceC12750aj, 1);
        C24750yX.A0G(context, 2);
        this.A01 = interfaceC12750aj;
        this.A00 = context;
    }

    public final String A00() {
        InterfaceC12750aj interfaceC12750aj = this.A01;
        String language = ((Locale) interfaceC12750aj.get()).getLanguage();
        char c = C3G5.A02.contains(((Locale) interfaceC12750aj.get()).getLanguage()) ? '\u3001' : ',';
        if (C3G5.A03.contains(language)) {
            String string = Character.toString(c);
            C24750yX.A0F(string);
            return string;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(c);
        return AnonymousClass001.A0g(sbA0k, ' ');
    }

    public final String A01(List list) throws Resources.NotFoundException {
        C24750yX.A0G(list, 0);
        int size = list.size();
        if (size == 0) {
            throw new IllegalArgumentException();
        }
        if (size == 1) {
            return (String) list.get(0);
        }
        if (size == 2) {
            String string = C18N.A0F(this.A00).getString(2132023654, list.get(0), list.get(1));
            C24750yX.A0C(string);
            return string;
        }
        Object objA00 = list.get(0);
        Context context = this.A00;
        String string2 = C18N.A0F(context).getString(2132023654);
        C24750yX.A0C(string2);
        C54714RJv c54714RJv = new C54714RJv(list.size() * 5);
        Formatter formatter = new Formatter(c54714RJv, C18N.A0F(context).getConfiguration().locale);
        for (int i = 1; i < size; i++) {
            formatter.format(string2, objA00, list.get(i));
            objA00 = c54714RJv.A00();
        }
        return objA00.toString();
    }

    public final String A02(List list) throws Resources.NotFoundException {
        C24750yX.A0G(list, 0);
        int size = list.size();
        if (size == 0) {
            throw new IllegalArgumentException();
        }
        if (size == 1) {
            return C18N.A0w(list, 0);
        }
        String string = C18N.A0F(this.A00).getString(2132023655, A01(list.subList(0, size - 1)), list.get(size - 1));
        C24750yX.A0C(string);
        return string;
    }
}
