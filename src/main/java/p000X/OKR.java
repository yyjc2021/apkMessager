package p000X;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes9.dex */
public final class OKR extends RuntimeException {
    public static final long serialVersionUID = 3026362227162912146L;
    public Throwable cause;
    public final List exceptions;
    public final String message;

    public OKR(Iterable iterable) {
        LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (iterable != null) {
            for (Object obj : iterable) {
                if (obj instanceof OKR) {
                    linkedHashSetA1B.addAll(((OKR) obj).exceptions);
                } else {
                    linkedHashSetA1B.add(obj == null ? AnonymousClass001.A0R("Throwable was null!") : obj);
                }
            }
        } else {
            linkedHashSetA1B.add(AnonymousClass001.A0R("errors was null"));
        }
        if (linkedHashSetA1B.isEmpty()) {
            throw AnonymousClass001.A0L("errors is empty");
        }
        arrayListA0t.addAll(linkedHashSetA1B);
        List listUnmodifiableList = Collections.unmodifiableList(arrayListA0t);
        this.exceptions = listUnmodifiableList;
        this.message = AbstractC10760Rg.A0D(listUnmodifiableList.size(), " exceptions occurred. ");
    }

    private void A00(String str, StringBuilder sb, Throwable th) {
        sb.append(str);
        sb.append(th);
        sb.append('\n');
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            sb.append("\t\tat ");
            sb.append(stackTraceElement);
            sb.append('\n');
        }
        if (th.getCause() != null) {
            sb.append("\tCaused by: ");
            A00("", sb, th.getCause());
        }
    }

    @Override // java.lang.Throwable
    public synchronized Throwable getCause() {
        Throwable okn;
        okn = this.cause;
        if (okn == null) {
            okn = new OKN();
            HashSet hashSetA0x = AnonymousClass001.A0x();
            Throwable th = okn;
            for (Throwable thA0T : this.exceptions) {
                if (!hashSetA0x.contains(thA0T)) {
                    hashSetA0x.add(thA0T);
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Throwable cause = thA0T.getCause();
                    if (cause != null && cause != thA0T) {
                        while (true) {
                            arrayListA0t.add(cause);
                            Throwable cause2 = cause.getCause();
                            if (cause2 == null || cause2 == cause) {
                                break;
                            }
                            cause = cause2;
                        }
                    }
                    Iterator it = arrayListA0t.iterator();
                    while (it.hasNext()) {
                        Throwable th2 = (Throwable) it.next();
                        if (hashSetA0x.contains(th2)) {
                            thA0T = AnonymousClass001.A0T("Duplicate found in causal chain so cropping to prevent loop ...");
                        } else {
                            hashSetA0x.add(th2);
                        }
                    }
                    try {
                        th.initCause(thA0T);
                    } catch (Throwable unused) {
                    }
                    Throwable cause3 = th.getCause();
                    if (cause3 != null && this.cause != cause3) {
                        while (true) {
                            Throwable cause4 = cause3.getCause();
                            if (cause4 == null || cause4 == cause3) {
                                break;
                            }
                            cause3 = cause4;
                        }
                        th = cause3;
                    }
                }
            }
            this.cause = okn;
        }
        return okn;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        StringBuilder sbA0l = AnonymousClass001.A0l(128);
        sbA0l.append(this);
        sbA0l.append('\n');
        for (StackTraceElement stackTraceElement : getStackTrace()) {
            sbA0l.append("\tat ");
            sbA0l.append(stackTraceElement);
            sbA0l.append('\n');
        }
        int i = 1;
        for (Throwable th : this.exceptions) {
            sbA0l.append("  ComposedException ");
            sbA0l.append(i);
            sbA0l.append(" :\n");
            A00("\t", sbA0l, th);
            i++;
        }
        printStream.println((Object) sbA0l.toString());
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        StringBuilder sbA0l = AnonymousClass001.A0l(128);
        sbA0l.append(this);
        sbA0l.append('\n');
        for (StackTraceElement stackTraceElement : getStackTrace()) {
            sbA0l.append("\tat ");
            sbA0l.append(stackTraceElement);
            sbA0l.append('\n');
        }
        int i = 1;
        for (Throwable th : this.exceptions) {
            sbA0l.append("  ComposedException ");
            sbA0l.append(i);
            sbA0l.append(" :\n");
            A00("\t", sbA0l, th);
            i++;
        }
        printWriter.println((Object) sbA0l.toString());
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }
}
