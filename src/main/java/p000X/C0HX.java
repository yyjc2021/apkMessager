package p000X;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* renamed from: X.0HX, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0HX {
    public boolean A03 = false;
    public List A00 = Collections.emptyList();
    public boolean A04 = false;
    public boolean A02 = false;
    public List A01 = new ArrayList();

    public void A02(String[] strArr) {
        this.A03 = true;
        int length = strArr.length;
        String[][] strArr2 = (String[][]) Array.newInstance((Class<?>) String.class, length, 2);
        for (int i = 0; i < length; i++) {
            strArr2[i] = new String[]{strArr[i], ".*"};
        }
        A03(strArr2);
    }

    public C0HY A00() {
        if (this.A03 && this.A00.isEmpty()) {
            throw AnonymousClass001.A0P("Field matchers cannot be empty when we are keeping value baesd on config.");
        }
        boolean z = this.A03;
        return new C0HY(this.A00, this.A01, false, z, this.A04, this.A02);
    }

    public void A01(String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Pattern.compile(str));
        arrayList.add(Pattern.compile(str2));
        arrayList.add(Pattern.compile(str3));
        this.A01.add(arrayList);
    }

    public void A03(String[][] strArr) {
        int length;
        if (strArr == null || (length = strArr.length) == 0) {
            return;
        }
        try {
            this.A00 = new ArrayList(length);
            int i = 0;
            do {
                String[] strArr2 = strArr[i];
                ArrayList arrayList = new ArrayList(strArr2.length);
                for (String str : strArr2) {
                    arrayList.add(Pattern.compile(str));
                }
                this.A00.add(arrayList);
                i++;
            } while (i < length);
        } catch (PatternSyntaxException unused) {
        }
    }
}
