package p000X;

import com.facebook.acra.util.JavaProcFileReader;
import com.facebook.litho.ComponentTree;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.3mN */
/* loaded from: classes3.dex */
public final class C79313mN extends RuntimeException {
    public final C41681s6 componentContext;
    public final ArrayList componentNameLayoutStack;
    public final HashMap customMetadata;
    public C89744Gn lastHandler;
    public final String logTag;
    public final String root;

    public C79313mN(C41681s6 c41681s6, String str, String str2, Throwable th) {
        this.componentContext = c41681s6;
        this.root = str;
        this.logTag = str2;
        this.componentNameLayoutStack = AnonymousClass001.A0t();
        this.customMetadata = AnonymousClass001.A0w();
        initCause(th);
        setStackTrace(new StackTraceElement[0]);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String str;
        C1GB c1gb;
        StringBuilder sb = new StringBuilder("Real Cause");
        Throwable cause = getCause();
        if (cause == null) {
            throw AnonymousClass001.A0O();
        }
        while (true) {
            Throwable cause2 = cause.getCause();
            if (cause2 == null) {
                break;
            }
            cause = cause2;
        }
        C41681s6 c41681s6 = this.componentContext;
        if (c41681s6 != null && (c1gb = c41681s6.A02) != null) {
            sb.append(" at <cls>");
            Class<?> cls = c1gb.getClass();
            sb.append(cls != null ? cls.getName() : null);
            sb.append("</cls>");
        }
        sb.append(" => ");
        sb.append(cause.getClass().getCanonicalName());
        sb.append(": ");
        sb.append(cause.getMessage());
        sb.append('\n');
        sb.append("Litho Context:");
        sb.append('\n');
        if (!this.componentNameLayoutStack.isEmpty()) {
            sb.append("  layout_stack: ");
            int size = this.componentNameLayoutStack.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i = size - 1;
                    sb.append((String) this.componentNameLayoutStack.get(size));
                    if (size != 0) {
                        sb.append(JavaProcFileReader.LS_SYMLINK_ARROW);
                    }
                    if (i < 0) {
                        break;
                    }
                    size = i;
                }
            }
            sb.append('\n');
        }
        C41681s6 c41681s62 = this.componentContext;
        if (c41681s62 == null || (str = c41681s62.A03.A01.A09) == null) {
            str = "";
        }
        if (!AbstractC18130li.A0Q(str) || (str = this.logTag) != null) {
            sb.append("  log_tag: ");
            sb.append(str);
            sb.append('\n');
        }
        String str2 = this.root;
        if (str2 != null) {
            AnonymousClass001.A1F("  tree_root: <cls>", str2, "</cls>", sb);
            sb.append('\n');
        }
        sb.append("  thread_name: ");
        sb.append(Thread.currentThread().getName());
        sb.append('\n');
        Iterator itA10 = AnonymousClass001.A10(this.customMetadata);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            String strA0j = AnonymousClass001.A0j(entryA13);
            String str3 = (String) entryA13.getValue();
            AnonymousClass001.A1F("  ", strA0j, ": ", sb);
            sb.append(str3);
            sb.append('\n');
        }
        String strA03 = C24750yX.A03(sb);
        int length = strA03.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            int i3 = length;
            if (!z) {
                i3 = i2;
            }
            boolean z2 = C24750yX.A00(strA03.charAt(i3), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i2++;
            } else {
                z = true;
            }
        }
        return strA03.subSequence(i2, length + 1).toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:32:0x000a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x000e A[PHI: r1
      0x000e: PHI (r1v2 java.lang.String) = (r1v0 java.lang.String), (r1v3 java.lang.String) binds: [B:33:0x000b, B:40:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C79313mN(ComponentTree componentTree, Throwable th) {
        String simpleName;
        String str;
        C1GB c1gb;
        if (componentTree != null) {
            synchronized (componentTree) {
                c1gb = componentTree.A03;
            }
            if (c1gb == null) {
                simpleName = null;
                if (componentTree == null) {
                    str = null;
                }
            } else {
                simpleName = c1gb.getSimpleName();
            }
            C41761sE c41761sE = componentTree.A0V.A03;
            if (c41761sE != null) {
                str = c41761sE.A01.A09;
            }
        }
        this(null, simpleName, str, th);
    }
}
