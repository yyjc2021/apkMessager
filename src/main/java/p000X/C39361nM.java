package p000X;

import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.smartcapture.logging.C0251MC;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1nM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39361nM extends AbstractC39331nJ {
    public int A00;
    public int A01;
    public long A02;
    public boolean A03;
    public char[] A04;
    public Reader A05;
    public boolean A06;
    public final int A07;
    public final C38581lf A08;

    public C39361nM(AbstractC91914Qt abstractC91914Qt, C39321nI c39321nI, C38581lf c38581lf, Reader reader, int i) {
        super(c39321nI, i);
        ((AbstractC39331nJ) this).A00 = abstractC91914Qt;
        this.A05 = reader;
        C39321nI.A00(c39321nI.A05);
        char[] cArrA03 = c39321nI.A0D.A03(0, 0);
        c39321nI.A05 = cArrA03;
        this.A04 = cArrA03;
        super.A05 = 0;
        super.A04 = 0;
        this.A08 = c38581lf;
        this.A07 = c38581lf.A0A;
        this.A06 = true;
    }

    public static char A00(C39361nM c39361nM) {
        char[] cArr = c39361nM.A04;
        int i = ((AbstractC90564Kn) c39361nM).A05;
        ((AbstractC90564Kn) c39361nM).A05 = i + 1;
        return cArr[i];
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0024, code lost:
    
        if (r6 == ':') goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a A[PHI: r0 r6
      0x003a: PHI (r0v3 int) = (r0v2 int), (r0v6 int) binds: [B:11:0x002c, B:15:0x0038] A[DONT_GENERATE, DONT_INLINE]
      0x003a: PHI (r6v3 char) = (r6v2 char), (r6v4 char) binds: [B:11:0x002c, B:15:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int A01() {
        int i = super.A05;
        if (i + 4 < super.A04) {
            char[] cArr = this.A04;
            char c = cArr[i];
            if (c != ':') {
                if (c == ' ' || c == '\t') {
                    i++;
                    super.A05 = i;
                    c = cArr[i];
                }
            }
            int i2 = i + 1;
            super.A05 = i2;
            char c2 = cArr[i2];
            if (c2 > ' ') {
                if (c2 != '/' && c2 != '#') {
                    super.A05 = i2 + 1;
                    return c2;
                }
            } else if (c2 == ' ' || c2 == '\t') {
                i2++;
                super.A05 = i2;
                c2 = cArr[i2];
                if (c2 > ' ') {
                }
            }
            return A04(true);
        }
        return A04(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00a6, code lost:
    
        return r2;
     */
    /* JADX WARN: Path cross not found for [B:61:?, B:12:0x002b], limit reached: 83 */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x006f A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x004a -> B:14:0x0030). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x009c -> B:14:0x0030). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int A02() throws C79393mV {
        char c;
        if (super.A05 < super.A04 || A0V()) {
            char[] cArr = this.A04;
            int i = super.A05;
            int i2 = i + 1;
            super.A05 = i2;
            char c2 = cArr[i];
            if (c2 <= ' ') {
                if (c2 != ' ') {
                    if (c2 == '\n') {
                        A0R(this, i2);
                    } else if (c2 == '\r') {
                        A0M();
                    } else if (c2 != '\t') {
                        A2I(c2);
                        throw C0RU.createAndThrow();
                    }
                }
                while (true) {
                    int i3 = super.A05;
                    if (i3 >= super.A04) {
                        break;
                    }
                    char[] cArr2 = this.A04;
                    i2 = i3 + 1;
                    super.A05 = i2;
                    c2 = cArr2[i3];
                    if (c2 <= ' ') {
                        if (c2 != ' ') {
                            if (c2 != '\n') {
                                break;
                            }
                            A0R(this, i2);
                        }
                    } else {
                        break;
                    }
                }
                while (true) {
                    if (super.A05 < super.A04 && !A0V()) {
                        break;
                    }
                    char[] cArr3 = this.A04;
                    int i4 = super.A05;
                    int i5 = i4 + 1;
                    super.A05 = i5;
                    c = cArr3[i4];
                    if (c <= ' ') {
                        if (c == '/') {
                            A0G();
                        } else {
                            if (c != '#' || (((AbstractC78133k5) this).A00 & AbstractC39331nJ.A04) == 0) {
                                break;
                            }
                            A0H();
                        }
                    } else if (c == ' ') {
                        continue;
                    } else if (c == '\n') {
                        A0R(this, i5);
                    } else if (c == '\r') {
                        A0M();
                    } else if (c != '\t') {
                        A2I(c);
                        break;
                    }
                }
                throw C0RU.createAndThrow();
            }
            if (c2 != '/' && c2 != '#') {
                return c2;
            }
            super.A05 = i2 - 1;
            while (true) {
                if (super.A05 < super.A04) {
                }
                char[] cArr32 = this.A04;
                int i42 = super.A05;
                int i52 = i42 + 1;
                super.A05 = i52;
                c = cArr32[i42];
                if (c <= ' ') {
                }
            }
            throw C0RU.createAndThrow();
        }
        A2G();
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x005b, code lost:
    
        if (r3.A05 < r3.A04) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0061, code lost:
    
        if (A0V() != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0075, code lost:
    
        throw A18(p000X.AbstractC10760Rg.A0k("Unexpected end-of-input within/between ", r3.A0B.A04(), " entries"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0076, code lost:
    
        r2 = r3.A04;
        r0 = r3.A05;
        r1 = r0 + 1;
        r3.A05 = r1;
        r2 = r2[r0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0082, code lost:
    
        if (r2 <= ' ') goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0086, code lost:
    
        if (r2 != '/') goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0088, code lost:
    
        A0G();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008e, code lost:
    
        if (r2 != '#') goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0095, code lost:
    
        if ((((p000X.AbstractC78133k5) r3).A00 & p000X.AbstractC39331nJ.A04) == 0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0097, code lost:
    
        A0H();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009b, code lost:
    
        if (r2 >= ' ') goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009f, code lost:
    
        if (r2 != '\n') goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a1, code lost:
    
        A0R(r3, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a7, code lost:
    
        if (r2 != '\r') goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a9, code lost:
    
        A0M();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00af, code lost:
    
        if (r2 == '\t') goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b1, code lost:
    
        A2I(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b6, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int A03(int i) throws C79393mV {
        if (i == 44) {
            while (true) {
                int i2 = super.A05;
                if (i2 >= super.A04) {
                    break;
                }
                char[] cArr = this.A04;
                int i3 = i2 + 1;
                super.A05 = i3;
                char c = cArr[i2];
                if (c > ' ') {
                    if (c != '/' && c != '#') {
                        return c;
                    }
                    super.A05 = i3 - 1;
                } else if (c < ' ') {
                    if (c == '\n') {
                        A0R(this, i3);
                    } else if (c == '\r') {
                        A0M();
                    } else if (c != '\t') {
                        A2I(c);
                        break;
                    }
                }
            }
        } else {
            A2J(i, AbstractC10760Rg.A0k(AbstractC76793hO.A00(696), this.A0B.A04(), " entries"));
        }
        throw C0RU.createAndThrow();
    }

    private final int A04(boolean z) throws C79393mV {
        while (true) {
            if (super.A05 >= super.A04 && !A0V()) {
                A2M(null, AbstractC10760Rg.A0k(" within/between ", this.A0B.A04(), " entries"));
                break;
            }
            char[] cArr = this.A04;
            int i = super.A05;
            int i2 = i + 1;
            super.A05 = i2;
            char c = cArr[i];
            if (c > ' ') {
                if (c == '/') {
                    A0G();
                } else if (c == '#' && (((AbstractC78133k5) this).A00 & AbstractC39331nJ.A04) != 0) {
                    A0H();
                } else {
                    if (z) {
                        return c;
                    }
                    if (c != ':') {
                        A2J(c, "was expecting a colon to separate field name and value");
                        break;
                    }
                    z = true;
                }
            } else if (c >= ' ') {
                continue;
            } else if (c == '\n') {
                A0R(this, i2);
            } else if (c == '\r') {
                A0M();
            } else if (c != '\t') {
                A2I(c);
                break;
            }
        }
        throw C0RU.createAndThrow();
    }

    private final EnumC39391nP A05() throws C79403mW {
        this.A0F = false;
        EnumC39391nP enumC39391nP = this.A0K;
        this.A0K = null;
        if (enumC39391nP == EnumC39391nP.A05) {
            A2f(this.A09, super.A08);
        } else if (enumC39391nP == EnumC39391nP.A06) {
            A2g(this.A09, super.A08);
        }
        A2L(enumC39391nP);
        return enumC39391nP;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private EnumC39391nP A06(int i) throws C79393mV {
        String str;
        String str2;
        double d;
        if (i != 39) {
            if (i == 73) {
                str = "Infinity";
                A0T("Infinity", 1);
                if ((((AbstractC78133k5) this).A00 & AbstractC39331nJ.A09) != 0) {
                    d = Double.POSITIVE_INFINITY;
                    return A2W(str, d);
                }
                str2 = "Non-standard token 'Infinity': enable `JsonReadFeature.ALLOW_NON_NUMERIC_NUMBERS` to allow";
                throw A18(str2);
            }
            if (i == 78) {
                str = "NaN";
                A0T("NaN", 1);
                if ((((AbstractC78133k5) this).A00 & AbstractC39331nJ.A09) != 0) {
                    d = Double.NaN;
                    return A2W(str, d);
                }
                str2 = "Non-standard token 'NaN': enable `JsonReadFeature.ALLOW_NON_NUMERIC_NUMBERS` to allow";
                throw A18(str2);
            }
            if (i == 93) {
                if (((C47o) this.A0B).A02 == 1) {
                }
                if (Character.isJavaIdentifierStart(i)) {
                }
            } else if (i != 43) {
                if (i == 44) {
                    if (((C47o) this.A0B).A02 != 0 && (((AbstractC78133k5) this).A00 & AbstractC39331nJ.A01) != 0) {
                        super.A05--;
                        return EnumC39391nP.A09;
                    }
                }
                if (Character.isJavaIdentifierStart(i)) {
                    A0U(AbstractC10760Rg.A0M("", (char) i), A2Z());
                } else {
                    A2J(i, AbstractC10760Rg.A0Z("expected a valid value ", A2Z()));
                }
            } else {
                if (super.A05 < super.A04 || A0V()) {
                    return A0A(A00(this), false, true);
                }
                A2M(EnumC39391nP.A0B, " in a Number value");
            }
        } else if ((((AbstractC78133k5) this).A00 & AbstractC39331nJ.A02) != 0) {
            C96504fY c96504fY = this.A0Q;
            char[] cArrA0F = c96504fY.A0F();
            int i2 = c96504fY.A00;
            while (true) {
                int i3 = i2;
                if (super.A05 >= super.A04 && !A0V()) {
                    A2M(EnumC39391nP.A0C, ": was expecting closing quote for a string value");
                    break;
                }
                char cA00 = A00(this);
                if (cA00 <= '\\') {
                    if (cA00 == '\\') {
                        cA00 = A2Q();
                    } else if (cA00 <= '\'') {
                        if (cA00 == '\'') {
                            c96504fY.A00 = i2;
                            return EnumC39391nP.A0C;
                        }
                        if (cA00 < ' ') {
                            A2h(cA00, "string value");
                        }
                    }
                }
                if (i2 >= cArrA0F.length) {
                    cArrA0F = c96504fY.A0G();
                    i3 = 0;
                }
                i2 = i3 + 1;
                cArrA0F[i3] = cA00;
            }
        } else if (Character.isJavaIdentifierStart(i)) {
        }
        throw C0RU.createAndThrow();
    }

    private final EnumC39391nP A07(int i) throws C79393mV {
        int i2 = super.A05;
        int i3 = i2 - 1;
        int i4 = super.A04;
        if (i == 48) {
            return A09(i3, false);
        }
        int i5 = 1;
        while (i2 < i4) {
            int i6 = i2 + 1;
            char c = this.A04[i2];
            if (c < '0') {
                if (c != '.') {
                }
                super.A05 = i6;
                return A08(c, i3, i6, i5, false);
            }
            if (c <= '9') {
                i5++;
                i2 = i6;
            }
            if ((c | ' ') != 101) {
                int i7 = i6 - 1;
                super.A05 = i7;
                if (((C47o) this.A0B).A02 == 0) {
                    A0Q(c);
                }
                this.A0Q.A0D(this.A04, i3, i7 - i3);
                return A2V(i5, false);
            }
            super.A05 = i6;
            return A08(c, i3, i6, i5, false);
        }
        super.A05 = i3;
        return A09(i3, false);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r10v0 ??, r10v1 ??, r10v9 ??, r10v8 ??, r10v6 ??, r10v5 ??, r10v4 ??, r10v3 ??, r10v7 ??, r10v2 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    private final p000X.EnumC39391nP A08(
    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r10v0 ??, r10v1 ??, r10v9 ??, r10v8 ??, r10v6 ??, r10v5 ??, r10v4 ??, r10v3 ??, r10v7 ??, r10v2 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r10v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:405)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    /* JADX WARN: Removed duplicated region for block: B:40:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0090 A[EDGE_INSN: B:43:0x0090->B:19:0x0041 BREAK  A[LOOP:0: B:54:0x00b9->B:149:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final EnumC39391nP A09(int i, boolean z) throws C79393mV {
        char cA00;
        boolean z2;
        int i2;
        EnumC39391nP enumC39391nP;
        String str;
        int i3 = i;
        if (z) {
            i3 = i + 1;
        }
        super.A05 = i3;
        C96504fY c96504fY = this.A0Q;
        char[] cArrA0F = c96504fY.A0F();
        int i4 = 0;
        if (z) {
            i4 = 1;
            cArrA0F[0] = '-';
        }
        int i5 = super.A05;
        if (i5 < super.A04) {
            char[] cArr = this.A04;
            super.A05 = i5 + 1;
            cA00 = cArr[i5];
        } else {
            EnumC39391nP enumC39391nP2 = EnumC39391nP.A0B;
            if (!A0V()) {
                A2M(enumC39391nP2, "No digit following sign");
                throw C0RU.createAndThrow();
            }
            cA00 = A00(this);
        }
        if (cA00 == '0') {
            int i6 = super.A05;
            int i7 = super.A04;
            if (i6 < i7) {
                char c = this.A04[i6];
                cA00 = '0';
                if (c >= '0' && c <= '9') {
                    if (i6 < i7 || A0V()) {
                        char[] cArr2 = this.A04;
                        int i8 = super.A05;
                        cA00 = cArr2[i8];
                        if (cA00 < '0' || cA00 > '9') {
                            cA00 = '0';
                            break;
                        }
                        if ((((AbstractC78133k5) this).A00 & AbstractC39331nJ.A05) == 0) {
                            throw A18(AbstractC10760Rg.A0Z("Invalid numeric value: ", "Leading zeroes not allowed"));
                        }
                        int i9 = i8 + 1;
                        super.A05 = i9;
                        if (cA00 == '0') {
                            do {
                                if (i9 >= super.A04 && !A0V()) {
                                    break;
                                }
                                char[] cArr3 = this.A04;
                                int i10 = super.A05;
                                cA00 = cArr3[i10];
                                if (cA00 < '0' || cA00 > '9') {
                                    cA00 = '0';
                                    break;
                                }
                                i9 = i10 + 1;
                                super.A05 = i9;
                            } while (cA00 == '0');
                        }
                    }
                }
            }
            throw C0RU.createAndThrow();
        }
        int i11 = 0;
        while (cA00 >= '0' && cA00 <= '9') {
            i11++;
            if (i4 >= cArrA0F.length) {
                cArrA0F = c96504fY.A0G();
                i4 = 0;
            }
            int i12 = i4 + 1;
            cArrA0F[i4] = cA00;
            if (super.A05 >= super.A04 && !A0V()) {
                i4 = i12;
                cA00 = 0;
                z2 = true;
                break;
            }
            char[] cArr4 = this.A04;
            int i13 = super.A05;
            super.A05 = i13 + 1;
            cA00 = cArr4[i13];
            i4 = i12;
        }
        z2 = false;
        if (i11 == 0 && (cA00 != '.' || !A1a(C39S.A01._mappedFeature))) {
            return A0A(cA00, z, false);
        }
        int i14 = -1;
        if (cA00 == '.') {
            if (i4 >= cArrA0F.length) {
                cArrA0F = c96504fY.A0G();
                i4 = 0;
            }
            int i15 = i4 + 1;
            cArrA0F[i4] = cA00;
            i4 = i15;
            i2 = 0;
            while (true) {
                if (super.A05 >= super.A04 && !A0V()) {
                    z2 = true;
                    break;
                }
                cA00 = A00(this);
                if (cA00 < '0' || cA00 > '9') {
                    break;
                }
                i2++;
                if (i15 >= cArrA0F.length) {
                    cArrA0F = c96504fY.A0G();
                    i4 = 0;
                }
                i15 = i4 + 1;
                cArrA0F[i4] = cA00;
                i4 = i15;
            }
            if (i2 == 0 && !A1a(C39S.A03._mappedFeature)) {
                str = "Decimal point not followed by a digit";
            }
            A2P(str, cA00);
            throw C0RU.createAndThrow();
        }
        i2 = -1;
        if ((cA00 | ' ') == 101) {
            if (i4 >= cArrA0F.length) {
                cArrA0F = c96504fY.A0G();
                i4 = 0;
            }
            int i16 = i4 + 1;
            cArrA0F[i4] = cA00;
            int i17 = super.A05;
            if (i17 >= super.A04) {
                enumC39391nP = EnumC39391nP.A0A;
                if (A0V()) {
                    cA00 = A00(this);
                }
                A2M(enumC39391nP, "expected a digit for number exponent");
                throw C0RU.createAndThrow();
            }
            char[] cArr5 = this.A04;
            super.A05 = i17 + 1;
            cA00 = cArr5[i17];
            if (cA00 == '-' || cA00 == '+') {
                if (i16 >= cArrA0F.length) {
                    cArrA0F = c96504fY.A0G();
                    i16 = 0;
                }
                int i18 = i16 + 1;
                cArrA0F[i16] = cA00;
                int i19 = super.A05;
                if (i19 >= super.A04) {
                    enumC39391nP = EnumC39391nP.A0A;
                    if (A0V()) {
                        cA00 = A00(this);
                    }
                    A2M(enumC39391nP, "expected a digit for number exponent");
                    throw C0RU.createAndThrow();
                }
                char[] cArr6 = this.A04;
                super.A05 = i19 + 1;
                cA00 = cArr6[i19];
                i16 = i18;
            }
            i14 = 0;
            while (cA00 <= '9' && cA00 >= '0') {
                i14++;
                if (i16 >= cArrA0F.length) {
                    cArrA0F = c96504fY.A0G();
                    i16 = 0;
                }
                i4 = i16 + 1;
                cArrA0F[i16] = cA00;
                if (super.A05 >= super.A04 && !A0V()) {
                    z2 = true;
                    break;
                }
                cA00 = A00(this);
                i16 = i4;
            }
            i4 = i16;
            if (i14 == 0) {
                str = "Exponent indicator not followed by a digit";
                A2P(str, cA00);
                throw C0RU.createAndThrow();
            }
        }
        if (!z2) {
            super.A05--;
            if (((C47o) this.A0B).A02 == 0) {
                A0Q(cA00);
            }
        }
        c96504fY.A00 = i4;
        return (i2 >= 0 || i14 >= 0) ? A2U(i11, i2, i14, z) : A2V(i11, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private EnumC39391nP A0A(int i, boolean z, boolean z2) throws C79393mV {
        String str;
        String str2;
        if (i != 73) {
            if (A1a(C39S.A02._mappedFeature) && z2) {
                if (!z) {
                    i = 43;
                    str = "JSON spec does not allow numbers to have plus signs: enable `JsonReadFeature.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS` to allow";
                }
                A2P(str, i);
            } else {
                str = z ? "expected digit (0-9) for valid numeric value" : "expected digit (0-9) to follow minus sign, for valid numeric value";
                A2P(str, i);
            }
        } else {
            if (super.A05 < super.A04 || A0V()) {
                i = A00(this);
                if (i == 78) {
                    str2 = z ? "-INF" : "+INF";
                } else {
                    if (i == 110) {
                        str2 = z ? "-Infinity" : "+Infinity";
                    }
                    if (A1a(C39S.A02._mappedFeature)) {
                        if (z) {
                        }
                        A2P(str, i);
                    }
                }
                A0T(str2, 3);
                if ((((AbstractC78133k5) this).A00 & AbstractC39331nJ.A09) != 0) {
                    return A2W(str2, z ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY);
                }
                throw A18(AbstractC10760Rg.A0k("Non-standard token '", str2, "': enable `JsonReadFeature.ALLOW_NON_NUMERIC_NUMBERS` to allow"));
            }
            A2M(EnumC39391nP.A0B, " in a Number value");
        }
        throw C0RU.createAndThrow();
    }

    private final EnumC39391nP A0B(boolean z) throws C79393mV {
        if (!A1a(C39S.A01._mappedFeature)) {
            A06(46);
            throw C0RU.createAndThrow();
        }
        int i = super.A05;
        int i2 = i - 1;
        if (z) {
            i2--;
        }
        return A08(46, i2, i, 0, z);
    }

    private final EnumC39391nP A0C(boolean z) throws C79393mV {
        int i = super.A05;
        int i2 = i;
        if (z) {
            i2 = i - 1;
        }
        int i3 = super.A04;
        if (i < i3) {
            char[] cArr = this.A04;
            int i4 = i + 1;
            char c = cArr[i];
            if (c > '9' || c < '0') {
                super.A05 = i4;
                return c == '.' ? A0B(z) : A0A(c, z, true);
            }
            if (c != '0') {
                int i5 = 1;
                while (i4 < i3) {
                    int i6 = i4 + 1;
                    char c2 = cArr[i4];
                    if (c2 < '0') {
                        if (c2 != '.') {
                        }
                        super.A05 = i6;
                        return A08(c2, i2, i6, i5, z);
                    }
                    if (c2 <= '9') {
                        i5++;
                        i4 = i6;
                    }
                    if ((c2 | ' ') != 101) {
                        int i7 = i6 - 1;
                        super.A05 = i7;
                        if (((C47o) this.A0B).A02 == 0) {
                            A0Q(c2);
                        }
                        this.A0Q.A0D(this.A04, i2, i7 - i2);
                        return A2V(i5, z);
                    }
                    super.A05 = i6;
                    return A08(c2, i2, i6, i5, z);
                }
            }
        }
        return A09(i2, z);
    }

    private final String A0D() {
        int i = super.A05;
        int i2 = this.A07;
        int[] iArr = AbstractC39331nJ.A06;
        while (true) {
            if (i >= super.A04) {
                break;
            }
            char[] cArr = this.A04;
            char c = cArr[i];
            if (c >= '\u0100' || iArr[c] == 0) {
                i2 = (i2 * 33) + c;
                i++;
            } else if (c == '\"') {
                super.A05 = i + 1;
                return this.A08.A01(cArr, i, i - i, i2);
            }
        }
        super.A05 = i;
        return A0F(i, i2, 34);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00f1 A[LOOP:3: B:46:0x00ab->B:65:0x00f1, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String A0E(int i) throws C79393mV {
        String str;
        int i2;
        if (i == 39 && (((AbstractC78133k5) this).A00 & AbstractC39331nJ.A02) != 0) {
            int i3 = super.A05;
            int i4 = this.A07;
            int i5 = super.A04;
            if (i3 < i5) {
                int[] iArr = AbstractC39331nJ.A06;
                do {
                    char[] cArr = this.A04;
                    char c = cArr[i3];
                    if (c != '\'') {
                        if (c < '\u0100' && iArr[c] != 0) {
                            break;
                        }
                        i4 = (i4 * 33) + c;
                        i3++;
                    } else {
                        super.A05 = i3 + 1;
                        return this.A08.A01(cArr, i3, i3 - i3, i4);
                    }
                } while (i3 < i5);
            }
            super.A05 = i3;
            return A0F(i3, i4, 39);
        }
        if ((((AbstractC78133k5) this).A00 & AbstractC39331nJ.A03) == 0) {
            str = "was expecting double-quote to start field name";
        } else {
            int[] iArr2 = C38511lY.A04;
            if (i >= 256 ? Character.isJavaIdentifierPart((char) i) : iArr2[i] == 0) {
                int i6 = super.A05;
                int i7 = this.A07;
                int i8 = super.A04;
                if (i6 < i8) {
                    do {
                        char[] cArr2 = this.A04;
                        char c2 = cArr2[i6];
                        if (c2 < '\u0100') {
                            if (iArr2[c2] != 0) {
                                int i9 = super.A05 - 1;
                                super.A05 = i6;
                                return this.A08.A01(cArr2, i9, i6 - i9, i7);
                            }
                        } else if (!Character.isJavaIdentifierPart(c2)) {
                            int i10 = super.A05 - 1;
                            super.A05 = i6;
                            return this.A08.A01(this.A04, i10, i6 - i10, i7);
                        }
                        i7 = (i7 * 33) + c2;
                        i6++;
                    } while (i6 < i8);
                }
                int i11 = super.A05 - 1;
                super.A05 = i6;
                C96504fY c96504fY = this.A0Q;
                c96504fY.A0D(this.A04, i11, i6 - i11);
                char[] cArrA0H = c96504fY.A0H();
                int i12 = c96504fY.A00;
                loop2: while (true) {
                    i2 = i12;
                    while (true) {
                        if (super.A05 >= super.A04 && !A0V()) {
                            break loop2;
                        }
                        char c3 = this.A04[super.A05];
                        if (c3 < '\u0100') {
                            if (iArr2[c3] != 0) {
                                break loop2;
                            }
                            super.A05++;
                            i7 = (i7 * 33) + c3;
                            i12 = i2 + 1;
                            cArrA0H[i2] = c3;
                            if (i12 < cArrA0H.length) {
                                cArrA0H = c96504fY.A0G();
                                i2 = 0;
                            }
                        } else {
                            if (!Character.isJavaIdentifierPart(c3)) {
                                break loop2;
                            }
                            super.A05++;
                            i7 = (i7 * 33) + c3;
                            i12 = i2 + 1;
                            cArrA0H[i2] = c3;
                            if (i12 < cArrA0H.length) {
                                break;
                            }
                        }
                    }
                }
                c96504fY.A00 = i2;
                char[] cArrA0I = c96504fY.A0I();
                int i13 = c96504fY.A02;
                if (i13 < 0) {
                    i13 = 0;
                }
                return this.A08.A01(cArrA0I, i13, c96504fY.A05(), i7);
            }
            str = "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name";
        }
        A2J(i, str);
        throw C0RU.createAndThrow();
    }

    private String A0F(int i, int i2, int i3) throws C79393mV {
        C96504fY c96504fY = this.A0Q;
        c96504fY.A0D(this.A04, i, super.A05 - i);
        char[] cArrA0H = c96504fY.A0H();
        int i4 = c96504fY.A00;
        while (true) {
            int i5 = i4;
            while (true) {
                if (super.A05 >= super.A04 && !A0V()) {
                    A2M(EnumC39391nP.A03, AbstractC76793hO.A00(242));
                    throw C0RU.createAndThrow();
                }
                char cA00 = A00(this);
                if (cA00 <= '\\') {
                    if (cA00 == '\\') {
                        cA00 = A2Q();
                    } else if (cA00 <= i3) {
                        if (cA00 == i3) {
                            c96504fY.A00 = i5;
                            char[] cArrA0I = c96504fY.A0I();
                            int i6 = c96504fY.A02;
                            if (i6 < 0) {
                                i6 = 0;
                            }
                            return this.A08.A01(cArrA0I, i6, c96504fY.A05(), i2);
                        }
                        if (cA00 < ' ') {
                            A2h(cA00, "name");
                        }
                    }
                }
                i2 = (i2 * 33) + cA00;
                i4 = i5 + 1;
                cArrA0H[i5] = cA00;
                if (i4 >= cArrA0H.length) {
                    cArrA0H = c96504fY.A0G();
                    i5 = 0;
                }
            }
        }
    }

    private void A0G() throws C79393mV {
        if ((((AbstractC78133k5) this).A00 & AbstractC39331nJ.A08) == 0) {
            A2J(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
        } else if (super.A05 < super.A04 || A0V()) {
            char cA00 = A00(this);
            if (cA00 != '/') {
                if (cA00 == '*') {
                    while (true) {
                        if (super.A05 >= super.A04 && !A0V()) {
                            break;
                        }
                        char[] cArr = this.A04;
                        int i = super.A05;
                        int i2 = i + 1;
                        super.A05 = i2;
                        char c = cArr[i];
                        if (c <= '*') {
                            if (c == '*') {
                                if (i2 >= super.A04 && !A0V()) {
                                    break;
                                }
                                char[] cArr2 = this.A04;
                                int i3 = super.A05;
                                if (cArr2[i3] == '/') {
                                    super.A05 = i3 + 1;
                                    return;
                                }
                            } else if (c >= ' ') {
                                continue;
                            } else if (c == '\n') {
                                A0R(this, i2);
                            } else if (c == '\r') {
                                A0M();
                            } else if (c != '\t') {
                                A2I(c);
                                break;
                            }
                        }
                    }
                } else {
                    A2J(cA00, "was expecting either '*' or '/' for a comment");
                }
            } else {
                A0H();
                return;
            }
        } else {
            A2M(null, " in a comment");
        }
        throw C0RU.createAndThrow();
    }

    private void A0H() throws C79393mV {
        while (true) {
            if (super.A05 >= super.A04 && !A0V()) {
                return;
            }
            char[] cArr = this.A04;
            int i = super.A05;
            int i2 = i + 1;
            super.A05 = i2;
            char c = cArr[i];
            if (c < ' ') {
                if (c == '\n') {
                    A0R(this, i2);
                    return;
                } else if (c == '\r') {
                    A0M();
                    return;
                } else if (c != '\t') {
                    A2I(c);
                    throw C0RU.createAndThrow();
                }
            }
        }
    }

    private final void A0I() throws C79393mV {
        int i = super.A05;
        int i2 = super.A04;
        if (i < i2) {
            int[] iArr = AbstractC39331nJ.A06;
            while (true) {
                char[] cArr = this.A04;
                char c = cArr[i];
                if (c >= '\u0100' || iArr[c] == 0) {
                    i++;
                    if (i >= i2) {
                        break;
                    }
                } else if (c == '\"') {
                    this.A0Q.A0D(cArr, i, i - i);
                    super.A05 = i + 1;
                    return;
                }
            }
        }
        C96504fY c96504fY = this.A0Q;
        char[] cArr2 = this.A04;
        int i3 = i - i;
        c96504fY.A08 = null;
        c96504fY.A02 = -1;
        c96504fY.A01 = 0;
        c96504fY.A04 = null;
        c96504fY.A09 = null;
        if (c96504fY.A06) {
            C96504fY.A01(c96504fY);
        } else if (c96504fY.A07 == null) {
            c96504fY.A07 = C96504fY.A04(c96504fY, i3);
        }
        c96504fY.A03 = 0;
        c96504fY.A00 = 0;
        c96504fY.A0C(cArr2, i, i3);
        super.A05 = i;
        char[] cArrA0H = c96504fY.A0H();
        int i4 = c96504fY.A00;
        int i5 = i4;
        int[] iArr2 = AbstractC39331nJ.A06;
        while (true) {
            if (super.A05 >= super.A04 && !A0V()) {
                A2M(EnumC39391nP.A0C, ": was expecting closing quote for a string value");
                throw C0RU.createAndThrow();
            }
            char[] cArr3 = this.A04;
            int i6 = super.A05;
            super.A05 = i6 + 1;
            char cA2Q = cArr3[i6];
            if (cA2Q < '\u0100' && iArr2[cA2Q] != 0) {
                if (cA2Q == '\"') {
                    c96504fY.A00 = i4;
                    return;
                } else if (cA2Q == '\\') {
                    cA2Q = A2Q();
                } else if (cA2Q < ' ') {
                    A2h(cA2Q, "string value");
                }
            }
            if (i4 >= cArrA0H.length) {
                cArrA0H = c96504fY.A0G();
                i5 = 0;
            }
            i4 = i5 + 1;
            cArrA0H[i5] = cA2Q;
            i5 = i4;
        }
    }

    private final void A0J() throws C79393mV {
        int i;
        char c;
        int i2 = super.A05;
        if (i2 + 4 < super.A04) {
            char[] cArr = this.A04;
            if (cArr[i2] == 'a') {
                int i3 = i2 + 1;
                if (cArr[i3] == 'l') {
                    int i4 = i3 + 1;
                    if (cArr[i4] == 's') {
                        int i5 = i4 + 1;
                        if (cArr[i5] == 'e' && ((c = cArr[(i = i5 + 1)]) < '0' || c == ']' || c == '}')) {
                            super.A05 = i;
                            return;
                        }
                    }
                }
            }
        }
        A0T("false", 1);
    }

    private final void A0K() throws C79393mV {
        int i;
        char c;
        int i2 = super.A05;
        if (i2 + 3 < super.A04) {
            char[] cArr = this.A04;
            if (cArr[i2] == 'u') {
                int i3 = i2 + 1;
                if (cArr[i3] == 'l') {
                    int i4 = i3 + 1;
                    if (cArr[i4] == 'l' && ((c = cArr[(i = i4 + 1)]) < '0' || c == ']' || c == '}')) {
                        super.A05 = i;
                        return;
                    }
                }
            }
        }
        A0T(StrictModeDI.empty, 1);
    }

    private final void A0L() throws C79393mV {
        int i;
        char c;
        int i2 = super.A05;
        if (i2 + 3 < super.A04) {
            char[] cArr = this.A04;
            if (cArr[i2] == 'r') {
                int i3 = i2 + 1;
                if (cArr[i3] == 'u') {
                    int i4 = i3 + 1;
                    if (cArr[i4] == 'e' && ((c = cArr[(i = i4 + 1)]) < '0' || c == ']' || c == '}')) {
                        super.A05 = i;
                        return;
                    }
                }
            }
        }
        A0T("true", 1);
    }

    @NeverInline
    private final void A0M() {
        if (super.A05 < super.A04 || A0V()) {
            char[] cArr = this.A04;
            int i = super.A05;
            if (cArr[i] == '\n') {
                super.A05 = i + 1;
            }
        }
        ((AbstractC90564Kn) this).A02++;
        ((AbstractC90564Kn) this).A03 = super.A05;
    }

    private final void A0N() throws C79393mV {
        this.A03 = false;
        int i = super.A05;
        int i2 = super.A04;
        char[] cArr = this.A04;
        while (true) {
            if (i >= i2) {
                super.A05 = i;
                if (!A0V()) {
                    A2M(EnumC39391nP.A0C, ": was expecting closing quote for a string value");
                    throw C0RU.createAndThrow();
                }
                i = super.A05;
                i2 = super.A04;
            }
            int i3 = i + 1;
            char c = cArr[i];
            if (c <= '\\') {
                if (c == '\\') {
                    super.A05 = i3;
                    A2Q();
                    i = super.A05;
                    i2 = super.A04;
                } else if (c <= '\"') {
                    if (c == '\"') {
                        super.A05 = i3;
                        return;
                    } else if (c < ' ') {
                        super.A05 = i3;
                        A2h(c, "string value");
                    }
                }
            }
            i = i3;
        }
    }

    private final void A0O() {
        int i = super.A05;
        this.A0J = this.A0I + i;
        this.A09 = ((AbstractC90564Kn) this).A02;
        super.A08 = i - ((AbstractC90564Kn) this).A03;
    }

    private void A0P(int i) throws C79393mV {
        EnumC39391nP enumC39391nP;
        if (i == 93) {
            A0O();
            C39381nO c39381nO = this.A0B;
            if (((C47o) c39381nO).A02 != 1) {
                A2e(i, '}');
                throw C0RU.createAndThrow();
            }
            c39381nO.A04 = null;
            this.A0B = c39381nO.A06;
            enumC39391nP = EnumC39391nP.A01;
            A2L(enumC39391nP);
        }
        if (i == 125) {
            A0O();
            C39381nO c39381nO2 = this.A0B;
            if (((C47o) c39381nO2).A02 != 2) {
                A2e(i, ']');
                throw C0RU.createAndThrow();
            }
            c39381nO2.A04 = null;
            this.A0B = c39381nO2.A06;
            enumC39391nP = EnumC39391nP.A02;
            A2L(enumC39391nP);
        }
    }

    private final void A0Q(int i) throws C79393mV {
        int i2 = super.A05 + 1;
        super.A05 = i2;
        if (i != 9) {
            if (i == 10) {
                A0R(this, i2);
            } else if (i == 13) {
                super.A05 = i2 - 1;
            } else if (i != 32) {
                A2J(i, "Expected space separating root-level values");
                throw C0RU.createAndThrow();
            }
        }
    }

    @NeverInline
    public static void A0R(AbstractC90564Kn abstractC90564Kn, int i) {
        abstractC90564Kn.A02++;
        abstractC90564Kn.A03 = i;
    }

    public static void A0S(C39361nM c39361nM) throws C91854Qn {
        if (((AbstractC90564Kn) c39361nM).A05 < ((AbstractC90564Kn) c39361nM).A04 || c39361nM.A0V()) {
            return;
        }
        c39361nM.A2H();
        throw C0RU.createAndThrow();
    }

    private final void A0T(String str, int i) throws C79393mV {
        char c;
        int length = str.length();
        int i2 = super.A05;
        int i3 = i2;
        if (i2 + length >= super.A04) {
            do {
                if ((i2 >= super.A04 && !A0V()) || this.A04[super.A05] != str.charAt(i)) {
                    break;
                }
                i2 = super.A05 + 1;
                super.A05 = i2;
                i++;
            } while (i < length);
            if (i2 >= super.A04 && !A0V()) {
                return;
            }
            c = this.A04[super.A05];
            if (c >= '0' || c == ']' || c == '}' || !Character.isJavaIdentifierPart(c)) {
                return;
            }
        } else {
            while (this.A04[i3] == str.charAt(i)) {
                i3 = super.A05 + 1;
                super.A05 = i3;
                i++;
                if (i >= length) {
                    c = this.A04[i3];
                    if (c >= '0') {
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
        A0U(str.substring(0, i), A2Z());
        throw C0RU.createAndThrow();
    }

    private void A0U(String str, String str2) throws C79393mV {
        StringBuilder sbA0o = AnonymousClass001.A0o(str);
        while (true) {
            if (super.A05 >= super.A04 && !A0V()) {
                break;
            }
            char c = this.A04[super.A05];
            if (!Character.isJavaIdentifierPart(c)) {
                break;
            }
            super.A05++;
            sbA0o.append(c);
            if (sbA0o.length() >= this.A0R.A09._maxErrorTokenLength) {
                sbA0o.append("...");
                break;
            }
        }
        throw A18(String.format("Unrecognized token '%s': was expecting %s", sbA0o, str2));
    }

    private boolean A0V() throws IOException {
        Reader reader = this.A05;
        if (reader != null) {
            int i = super.A04;
            long j = this.A0I + i;
            this.A0I = j;
            ((AbstractC90564Kn) this).A03 -= i;
            ((C4HR) this).A02.A06(j);
            char[] cArr = this.A04;
            int i2 = reader.read(cArr, 0, cArr.length);
            if (i2 > 0) {
                this.A02 -= i;
                super.A05 = 0;
                super.A04 = i2;
                return true;
            }
            super.A04 = 0;
            super.A05 = 0;
            A2c();
            if (i2 == 0) {
                throw AnonymousClass001.A0H(AbstractC10760Rg.A0V("Reader returned 0 characters when trying to read ", super.A04));
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        if (A22() == p000X.EnumC39391nP.A0B) goto L16;
     */
    @Override // p000X.AbstractC78133k5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int A15() throws C79403mW {
        if (((C4HR) this).A01 == EnumC39391nP.A03) {
            this.A0F = false;
            EnumC39391nP enumC39391nP = this.A0K;
            this.A0K = null;
            A2L(enumC39391nP);
            if (enumC39391nP != EnumC39391nP.A0B) {
                if (enumC39391nP == EnumC39391nP.A05) {
                    A2f(this.A09, super.A08);
                } else if (enumC39391nP == EnumC39391nP.A06) {
                    A2g(this.A09, super.A08);
                    return -1;
                }
                return -1;
            }
            return A1f();
        }
    }

    @Override // p000X.AbstractC78133k5
    public void A1N(Writer writer) throws IOException {
        int i = super.A04;
        int i2 = super.A05;
        int i3 = i - i2;
        if (i3 >= 1) {
            super.A05 = i2 + i3;
            writer.write(this.A04, i2, i3);
        }
    }

    @Override // p000X.AbstractC78133k5
    public final int A1w() throws C79393mV {
        EnumC39391nP enumC39391nP = ((C4HR) this).A01;
        if (enumC39391nP == null) {
            return 0;
        }
        int i = enumC39391nP._id;
        if (i == 5) {
            return this.A0B.A05.length();
        }
        if (i != 6) {
            if (i != 7 && i != 8) {
                return enumC39391nP._serializedChars.length;
            }
        } else if (this.A03) {
            this.A03 = false;
            A0I();
        }
        return this.A0Q.A05();
    }

    @Override // p000X.AbstractC78133k5
    public final int A1x() throws C79393mV {
        EnumC39391nP enumC39391nP = ((C4HR) this).A01;
        if (enumC39391nP != null) {
            int i = enumC39391nP._id;
            if (i != 6) {
                if (i == 7 || i == 8) {
                }
            } else if (this.A03) {
                this.A03 = false;
                A0I();
            }
            int i2 = this.A0Q.A02;
            if (i2 >= 0) {
                return i2;
            }
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ab, code lost:
    
        if (r19._paddingReadBehaviour == p000X.EnumC38311lE.PADDING_REQUIRED) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ad, code lost:
    
        r18.A05 = r11 - 1;
        A2i(r19);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0118, code lost:
    
        r18.A03 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x011a, code lost:
    
        if (r3 <= 0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x011c, code lost:
    
        r7 = r7 + r3;
        r20.write(r5, 0, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0123, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:?, code lost:
    
        throw p000X.C0RU.createAndThrow();
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00fe A[SYNTHETIC] */
    @Override // p000X.AbstractC78133k5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A1z(C38301lD c38301lD, OutputStream outputStream) throws IOException {
        int iA01;
        int i;
        if (!this.A03 || ((C4HR) this).A01 != EnumC39391nP.A0C) {
            byte[] bArrA29 = A29(c38301lD);
            outputStream.write(bArrA29);
            return bArrA29.length;
        }
        C39321nI c39321nI = this.A0R;
        byte[] bArrA05 = c39321nI.A05();
        try {
            int length = bArrA05.length - 3;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                A0S(this);
                char cA00 = A00(this);
                if (cA00 > ' ') {
                    int iA012 = c38301lD.A01(cA00);
                    if (iA012 < 0) {
                        if (cA00 == '\"') {
                            break;
                        }
                        iA012 = A2S(c38301lD, cA00, 0);
                        if (iA012 < 0) {
                        }
                    }
                    if (i2 > length) {
                        i3 += i2;
                        outputStream.write(bArrA05, 0, i2);
                        i2 = 0;
                    }
                    A0S(this);
                    char cA002 = A00(this);
                    int iA013 = c38301lD.A01(cA002);
                    if (iA013 < 0) {
                        iA013 = A2S(c38301lD, cA002, 1);
                    }
                    int i4 = (iA012 << 6) | iA013;
                    A0S(this);
                    char[] cArr = this.A04;
                    int i5 = super.A05;
                    int i6 = i5 + 1;
                    super.A05 = i6;
                    char c = cArr[i5];
                    int iA014 = c38301lD.A01(c);
                    if (iA014 >= 0) {
                        int i7 = (i4 << 6) | iA014;
                        A0S(this);
                        char[] cArr2 = this.A04;
                        int i8 = super.A05;
                        i6 = i8 + 1;
                        super.A05 = i6;
                        char c2 = cArr2[i8];
                        iA01 = c38301lD.A01(c2);
                        if (iA01 < 0) {
                            if (iA01 != -2) {
                                if (c2 == '\"') {
                                    int i9 = i7 >> 2;
                                    int i10 = i2 + 1;
                                    bArrA05[i2] = (byte) (i9 >> 8);
                                    i2 = i10 + 1;
                                    bArrA05[i10] = (byte) i9;
                                } else {
                                    iA01 = A2S(c38301lD, c2, 3);
                                    if (iA01 == -2) {
                                    }
                                }
                            }
                            int i11 = i7 >> 2;
                            int i12 = i2 + 1;
                            bArrA05[i2] = (byte) (i11 >> 8);
                            i2 = i12 + 1;
                            bArrA05[i12] = (byte) i11;
                        }
                        int i13 = (i7 << 6) | iA01;
                        int i14 = i2 + 1;
                        bArrA05[i2] = (byte) (i13 >> 16);
                        int i15 = i14 + 1;
                        bArrA05[i14] = (byte) (i13 >> 8);
                        i = i15 + 1;
                        bArrA05[i15] = (byte) i13;
                        i2 = i;
                    } else {
                        if (iA014 != -2) {
                            if (c == '\"') {
                                int i16 = i2 + 1;
                                bArrA05[i2] = (byte) (i4 >> 4);
                                if (c38301lD._paddingReadBehaviour != EnumC38311lE.PADDING_REQUIRED) {
                                    i2 = i16;
                                }
                            } else {
                                iA014 = A2S(c38301lD, c, 2);
                                if (iA014 == -2) {
                                }
                                int i72 = (i4 << 6) | iA014;
                                A0S(this);
                                char[] cArr22 = this.A04;
                                int i82 = super.A05;
                                i6 = i82 + 1;
                                super.A05 = i6;
                                char c22 = cArr22[i82];
                                iA01 = c38301lD.A01(c22);
                                if (iA01 < 0) {
                                }
                                int i132 = (i72 << 6) | iA01;
                                int i142 = i2 + 1;
                                bArrA05[i2] = (byte) (i132 >> 16);
                                int i152 = i142 + 1;
                                bArrA05[i142] = (byte) (i132 >> 8);
                                i = i152 + 1;
                                bArrA05[i152] = (byte) i132;
                                i2 = i;
                            }
                        }
                        A0S(this);
                        char cA003 = A00(this);
                        if (cA003 != c38301lD._paddingChar && A2S(c38301lD, cA003, 3) != -2) {
                            throw AbstractC90564Kn.A0v(c38301lD, AbstractC10760Rg.A0b("expected padding character '", "'", c38301lD._paddingChar), cA003, 3);
                        }
                        i = i2 + 1;
                        bArrA05[i2] = (byte) (i4 >> 4);
                        i2 = i;
                    }
                }
            }
        } finally {
            c39321nI.A01(bArrA05);
        }
    }

    @Override // p000X.AbstractC78133k5
    public C83703uc A20() {
        int i = super.A05;
        return new C83703uc(A2X(), ((AbstractC90564Kn) this).A02, (i - ((AbstractC90564Kn) this).A03) + 1, -1L, i + this.A0I);
    }

    @Override // p000X.AbstractC78133k5
    public C83703uc A21() {
        C39281nE c39281nEA2X;
        long j;
        int i;
        int i2;
        if (((C4HR) this).A01 == EnumC39391nP.A03) {
            j = this.A0I + (this.A02 - 1);
            c39281nEA2X = A2X();
            i = this.A01;
            i2 = this.A00;
        } else {
            c39281nEA2X = A2X();
            j = this.A0J - 1;
            i = this.A09;
            i2 = super.A08;
        }
        return new C83703uc(c39281nEA2X, i, i2, -1L, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0048 A[PHI: r3
      0x0048: PHI (r3v1 int) = (r3v0 int), (r3v5 int) binds: [B:14:0x0029, B:21:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a6  */
    @Override // p000X.AbstractC78133k5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final EnumC39391nP A22() throws C79403mW, C79393mV {
        EnumC39391nP enumC39391nPA0C;
        EnumC39391nP enumC39391nP = ((C4HR) this).A01;
        EnumC39391nP enumC39391nP2 = EnumC39391nP.A03;
        if (enumC39391nP == enumC39391nP2) {
            return A05();
        }
        super.A06 = 0;
        if (this.A03) {
            A0N();
        }
        int iA02 = A02();
        if (iA02 < 0) {
            close();
            ((C4HR) this).A01 = null;
            return null;
        }
        this.A0O = null;
        if ((iA02 | 32) != 125) {
            C39381nO c39381nO = this.A0B;
            int i = ((C47o) c39381nO).A00 + 1;
            ((C47o) c39381nO).A00 = i;
            if (((C47o) c39381nO).A02 != 0 && i > 0) {
                iA02 = A03(iA02);
                if ((((AbstractC78133k5) this).A00 & AbstractC39331nJ.A0A) != 0 && (iA02 | 32) == 125) {
                    A0P(iA02);
                }
            }
            boolean z = ((C47o) this.A0B).A02 == 2;
            if (z) {
                int i2 = super.A05;
                this.A02 = i2;
                this.A01 = ((AbstractC90564Kn) this).A02;
                this.A00 = i2 - ((AbstractC90564Kn) this).A03;
                this.A0B.A06(iA02 == 34 ? A0D() : A0E(iA02));
                A2L(enumC39391nP2);
                iA02 = A01();
            }
            A0O();
            if (iA02 == 34) {
                this.A03 = true;
                enumC39391nPA0C = EnumC39391nP.A0C;
            } else if (iA02 != 43) {
                if (iA02 == 91) {
                    if (!z) {
                        A2f(this.A09, super.A08);
                    }
                    enumC39391nPA0C = EnumC39391nP.A05;
                } else if (iA02 == 102) {
                    A0J();
                    enumC39391nPA0C = EnumC39391nP.A08;
                } else if (iA02 == 110) {
                    A0K();
                    enumC39391nPA0C = EnumC39391nP.A09;
                } else if (iA02 == 116) {
                    A0L();
                    enumC39391nPA0C = EnumC39391nP.A0D;
                } else if (iA02 == 123) {
                    if (!z) {
                        A2g(this.A09, super.A08);
                    }
                    enumC39391nPA0C = EnumC39391nP.A06;
                } else {
                    if (iA02 == 125) {
                        A2J(iA02, "expected a value");
                        throw C0RU.createAndThrow();
                    }
                    if (iA02 == 45) {
                        enumC39391nPA0C = A0C(true);
                    } else if (iA02 != 46) {
                        switch (iA02) {
                            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                            case 49:
                            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                            case 51:
                            case 52:
                            case 53:
                            case 54:
                            case 55:
                            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                            case 57:
                                enumC39391nPA0C = A07(iA02);
                                break;
                            default:
                                enumC39391nPA0C = A06(iA02);
                                break;
                        }
                    } else {
                        enumC39391nPA0C = A0B(false);
                    }
                }
            } else if (A1a(C39S.A02._mappedFeature)) {
                enumC39391nPA0C = A0C(false);
            }
            if (!z) {
                A2L(enumC39391nPA0C);
                return enumC39391nPA0C;
            }
            this.A0K = enumC39391nPA0C;
        }
        return ((C4HR) this).A01;
    }

    @Override // p000X.AbstractC78133k5
    public Object A23() {
        return this.A05;
    }

    @Override // p000X.AbstractC78133k5
    public final String A24() throws C79393mV {
        EnumC39391nP enumC39391nP = ((C4HR) this).A01;
        if (enumC39391nP == EnumC39391nP.A0C) {
            if (this.A03) {
                this.A03 = false;
                A0I();
            }
        } else {
            if (enumC39391nP == null) {
                return null;
            }
            int i = enumC39391nP._id;
            if (i == 5) {
                return this.A0B.A05;
            }
            if (i != 6 && i != 7 && i != 8) {
                return enumC39391nP._serialized;
            }
        }
        return this.A0Q.A07();
    }

    @Override // p000X.AbstractC78133k5
    public final String A25() throws C79393mV {
        EnumC39391nP enumC39391nP = ((C4HR) this).A01;
        if (enumC39391nP != EnumC39391nP.A0C) {
            return enumC39391nP == EnumC39391nP.A03 ? A1p() : super.A2F();
        }
        if (this.A03) {
            this.A03 = false;
            A0I();
        }
        return this.A0Q.A07();
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0113  */
    @Override // p000X.AbstractC78133k5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A26() throws C79403mW, C79393mV {
        EnumC39391nP enumC39391nPA0B;
        EnumC39391nP enumC39391nPA0C;
        super.A06 = 0;
        EnumC39391nP enumC39391nP = ((C4HR) this).A01;
        EnumC39391nP enumC39391nP2 = EnumC39391nP.A03;
        if (enumC39391nP == enumC39391nP2) {
            A05();
            return null;
        }
        if (this.A03) {
            A0N();
        }
        int iA02 = A02();
        if (iA02 < 0) {
            close();
            ((C4HR) this).A01 = null;
            return null;
        }
        this.A0O = null;
        if ((iA02 | 32) == 125) {
            A0P(iA02);
            return null;
        }
        C39381nO c39381nO = this.A0B;
        int i = ((C47o) c39381nO).A00 + 1;
        ((C47o) c39381nO).A00 = i;
        if (((C47o) c39381nO).A02 != 0 && i > 0) {
            iA02 = A03(iA02);
            if ((((AbstractC78133k5) this).A00 & AbstractC39331nJ.A0A) != 0 && (iA02 | 32) == 125) {
                A0P(iA02);
                return null;
            }
        }
        int i2 = ((C47o) this.A0B).A02;
        if (i2 != 2) {
            A0O();
            if (iA02 == 34) {
                this.A03 = true;
                enumC39391nPA0B = EnumC39391nP.A0C;
            } else if (iA02 == 91) {
                A2f(this.A09, super.A08);
                enumC39391nPA0B = EnumC39391nP.A05;
            } else if (iA02 == 102) {
                A0T("false", 1);
                enumC39391nPA0B = EnumC39391nP.A08;
            } else if (iA02 == 110) {
                A0T(StrictModeDI.empty, 1);
                enumC39391nPA0B = EnumC39391nP.A09;
            } else if (iA02 == 116) {
                A0T("true", 1);
                enumC39391nPA0B = EnumC39391nP.A0D;
            } else if (iA02 != 123) {
                switch (iA02) {
                    case 44:
                        if (i2 != 0 && (((AbstractC78133k5) this).A00 & AbstractC39331nJ.A01) != 0) {
                            super.A05--;
                            enumC39391nPA0B = EnumC39391nP.A09;
                            break;
                        } else {
                            enumC39391nPA0B = A06(iA02);
                            break;
                        }
                        break;
                    case 45:
                        enumC39391nPA0B = A0C(true);
                        break;
                    case 46:
                        enumC39391nPA0B = A0B(false);
                        break;
                    default:
                        switch (iA02) {
                            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                            case 49:
                            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                            case 51:
                            case 52:
                            case 53:
                            case 54:
                            case 55:
                            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                            case 57:
                                enumC39391nPA0B = A07(iA02);
                                break;
                        }
                }
            } else {
                A2g(this.A09, super.A08);
                enumC39391nPA0B = EnumC39391nP.A06;
            }
            A2L(enumC39391nPA0B);
            return null;
        }
        int i3 = super.A05;
        this.A02 = i3;
        this.A01 = ((AbstractC90564Kn) this).A02;
        this.A00 = i3 - ((AbstractC90564Kn) this).A03;
        String strA0D = iA02 == 34 ? A0D() : A0E(iA02);
        this.A0B.A06(strA0D);
        A2L(enumC39391nP2);
        int iA01 = A01();
        A0O();
        if (iA01 == 34) {
            this.A03 = true;
            this.A0K = EnumC39391nP.A0C;
            return strA0D;
        }
        if (iA01 != 43) {
            if (iA01 == 91) {
                enumC39391nPA0C = EnumC39391nP.A05;
            } else if (iA01 == 102) {
                A0J();
                enumC39391nPA0C = EnumC39391nP.A08;
            } else if (iA01 == 110) {
                A0K();
                enumC39391nPA0C = EnumC39391nP.A09;
            } else if (iA01 == 116) {
                A0L();
                enumC39391nPA0C = EnumC39391nP.A0D;
            } else if (iA01 == 123) {
                enumC39391nPA0C = EnumC39391nP.A06;
            } else if (iA01 == 45) {
                enumC39391nPA0C = A0C(true);
            } else if (iA01 != 46) {
                switch (iA01) {
                    case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                    case 49:
                    case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case C0251MC.android_payment.__CONFIG__ /* 56 */:
                    case 57:
                        enumC39391nPA0C = A07(iA01);
                        break;
                    default:
                        enumC39391nPA0C = A06(iA01);
                        break;
                }
            } else {
                enumC39391nPA0C = A0B(false);
            }
        } else if (A1a(C39S.A02._mappedFeature)) {
            enumC39391nPA0C = A0C(false);
        }
        this.A0K = enumC39391nPA0C;
        return strA0D;
    }

    @Override // p000X.AbstractC78133k5
    public final String A27() throws C79403mW, C79393mV {
        if (((C4HR) this).A01 == EnumC39391nP.A03) {
            this.A0F = false;
            EnumC39391nP enumC39391nP = this.A0K;
            this.A0K = null;
            A2L(enumC39391nP);
            if (enumC39391nP == EnumC39391nP.A0C) {
                if (this.A03) {
                    this.A03 = false;
                    A0I();
                }
                return this.A0Q.A07();
            }
            if (enumC39391nP == EnumC39391nP.A05) {
                A2f(this.A09, super.A08);
                return null;
            }
            if (enumC39391nP == EnumC39391nP.A06) {
                A2g(this.A09, super.A08);
                return null;
            }
        } else if (A22() == EnumC39391nP.A0C) {
            return A24();
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00bd, code lost:
    
        if (r11._paddingReadBehaviour != p000X.EnumC38311lE.PADDING_REQUIRED) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00bf, code lost:
    
        r10.A05 = r4 - 1;
        A2i(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x010c, code lost:
    
        r1 = r3.A05();
        r10.A0O = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0112, code lost:
    
        r10.A03 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0115, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:?, code lost:
    
        throw p000X.C0RU.createAndThrow();
     */
    @Override // p000X.AbstractC78133k5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte[] A29(C38301lD c38301lD) throws C79393mV {
        byte[] bArr;
        EnumC39391nP enumC39391nP = ((C4HR) this).A01;
        if (enumC39391nP != EnumC39391nP.A07 || (bArr = this.A0O) == null) {
            if (enumC39391nP != EnumC39391nP.A0C) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(AbstractC93724aA.A00(111));
                sbA0k.append(enumC39391nP);
                throw A18(AnonymousClass001.A0e(") not VALUE_STRING or VALUE_EMBEDDED_OBJECT, can not access as binary", sbA0k));
            }
            if (this.A03) {
                try {
                    C8R0 c8r0A2Y = A2Y();
                    while (true) {
                        A0S(this);
                        char cA00 = A00(this);
                        if (cA00 > ' ') {
                            int iA01 = c38301lD.A01(cA00);
                            if (iA01 < 0) {
                                if (cA00 == '\"') {
                                    break;
                                }
                                iA01 = A2S(c38301lD, cA00, 0);
                                if (iA01 < 0) {
                                }
                            }
                            A0S(this);
                            char cA002 = A00(this);
                            int iA012 = c38301lD.A01(cA002);
                            if (iA012 < 0) {
                                iA012 = A2S(c38301lD, cA002, 1);
                            }
                            int i = (iA01 << 6) | iA012;
                            A0S(this);
                            char[] cArr = this.A04;
                            int i2 = super.A05;
                            int i3 = i2 + 1;
                            super.A05 = i3;
                            char c = cArr[i2];
                            int iA013 = c38301lD.A01(c);
                            if (iA013 < 0) {
                                if (iA013 != -2) {
                                    if (c == '\"') {
                                        c8r0A2Y.A02(i >> 4);
                                        break;
                                    }
                                    iA013 = A2S(c38301lD, c, 2);
                                    if (iA013 == -2) {
                                    }
                                }
                                A0S(this);
                                char cA003 = A00(this);
                                if (cA003 != c38301lD._paddingChar && A2S(c38301lD, cA003, 3) != -2) {
                                    throw AbstractC90564Kn.A0v(c38301lD, AbstractC10760Rg.A0b("expected padding character '", "'", c38301lD._paddingChar), cA003, 3);
                                }
                                c8r0A2Y.A02(i >> 4);
                            }
                            int i4 = (i << 6) | iA013;
                            A0S(this);
                            char[] cArr2 = this.A04;
                            int i5 = super.A05;
                            i3 = i5 + 1;
                            super.A05 = i3;
                            char c2 = cArr2[i5];
                            int iA014 = c38301lD.A01(c2);
                            if (iA014 < 0) {
                                if (iA014 != -2) {
                                    if (c2 == '\"') {
                                        c8r0A2Y.A04(i4 >> 2);
                                        break;
                                    }
                                    iA014 = A2S(c38301lD, c2, 3);
                                    if (iA014 == -2) {
                                    }
                                }
                                c8r0A2Y.A04(i4 >> 2);
                            }
                            c8r0A2Y.A03((i4 << 6) | iA014);
                        }
                    }
                } catch (IllegalArgumentException e) {
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append("Failed to decode VALUE_STRING as base64 (");
                    sbA0k2.append(c38301lD);
                    sbA0k2.append("): ");
                    throw A18(AnonymousClass001.A0e(e.getMessage(), sbA0k2));
                }
            } else {
                bArr = this.A0O;
                if (bArr == null) {
                    C8R0 c8r0A2Y2 = A2Y();
                    A2K(c38301lD, c8r0A2Y2, A24());
                    byte[] bArrA05 = c8r0A2Y2.A05();
                    this.A0O = bArrA05;
                    return bArrA05;
                }
            }
        }
        return bArr;
    }

    @Override // p000X.AbstractC78133k5
    public final char[] A2A() throws C79393mV {
        EnumC39391nP enumC39391nP = ((C4HR) this).A01;
        if (enumC39391nP == null) {
            return null;
        }
        int i = enumC39391nP._id;
        if (i != 5) {
            if (i != 6) {
                if (i != 7 && i != 8) {
                    return enumC39391nP._serializedChars;
                }
            } else if (this.A03) {
                this.A03 = false;
                A0I();
            }
            return this.A0Q.A0I();
        }
        if (!this.A0F) {
            String str = this.A0B.A05;
            int length = str.length();
            char[] cArrA03 = this.A0P;
            if (cArrA03 == null) {
                C39321nI c39321nI = this.A0R;
                C39321nI.A00(c39321nI.A04);
                cArrA03 = c39321nI.A0D.A03(3, length);
                c39321nI.A04 = cArrA03;
            } else {
                if (cArrA03.length < length) {
                    cArrA03 = new char[length];
                }
                str.getChars(0, length, cArrA03, 0);
                this.A0F = true;
            }
            this.A0P = cArrA03;
            str.getChars(0, length, cArrA03, 0);
            this.A0F = true;
        }
        return this.A0P;
    }

    @Override // p000X.C4HR
    public C83703uc A2E() {
        int i = super.A05 - 1;
        return new C83703uc(A2X(), ((AbstractC90564Kn) this).A02, (i - ((AbstractC90564Kn) this).A03) + 1, -1L, i + this.A0I);
    }

    @Override // p000X.C4HR
    public final String A2F() throws C79393mV {
        EnumC39391nP enumC39391nP = ((C4HR) this).A01;
        if (enumC39391nP != EnumC39391nP.A0C) {
            return enumC39391nP == EnumC39391nP.A03 ? A1p() : super.A2F();
        }
        if (this.A03) {
            this.A03 = false;
            A0I();
        }
        return this.A0Q.A07();
    }

    @Override // p000X.AbstractC90564Kn
    public char A2Q() throws C79393mV {
        if (super.A05 < super.A04 || A0V()) {
            char[] cArr = this.A04;
            int i = super.A05;
            int i2 = i + 1;
            super.A05 = i2;
            char c = cArr[i];
            if (c != '\"' && c != '/' && c != '\\') {
                if (c == 'b') {
                    return '\b';
                }
                if (c == 'f') {
                    return '\f';
                }
                if (c == 'n') {
                    return '\n';
                }
                if (c == 'r') {
                    return '\r';
                }
                if (c == 't') {
                    return '\t';
                }
                if (c == 'u') {
                    int i3 = 0;
                    int i4 = 0;
                    do {
                        if (i2 < super.A04 || A0V()) {
                            char[] cArr2 = this.A04;
                            int i5 = super.A05;
                            i2 = i5 + 1;
                            super.A05 = i2;
                            char c2 = cArr2[i5];
                            int i6 = C38511lY.A01[c2 & '\u00ff'];
                            if (i6 < 0) {
                                A2J(c2, "expected a hex-digit for character escape sequence");
                            } else {
                                i4 = (i4 << 4) | i6;
                                i3++;
                            }
                        } else {
                            A2M(EnumC39391nP.A0C, " in character escape sequence");
                        }
                    } while (i3 < 4);
                    return (char) i4;
                }
                A2d(c);
            }
            return c;
        }
        A2M(EnumC39391nP.A0C, " in character escape sequence");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC90564Kn
    public void A2b() {
        char[] cArr;
        C38581lf c38581lf;
        super.A2b();
        C38581lf c38581lf2 = this.A08;
        if ((!c38581lf2.A06) && (c38581lf = c38581lf2.A0B) != null && c38581lf2.A05) {
            C38601lh c38601lh = new C38601lh(c38581lf2);
            int i = c38601lh.A01;
            AtomicReference atomicReference = c38581lf.A0C;
            C38601lh c38601lh2 = (C38601lh) atomicReference.get();
            if (i != c38601lh2.A01) {
                if (i > 12000) {
                    c38601lh = new C38601lh(new C38591lg[32], new String[64]);
                }
                C1GT.A00(atomicReference, c38601lh2, c38601lh);
            }
            c38581lf2.A06 = true;
        }
        if (!this.A06 || (cArr = this.A04) == null) {
            return;
        }
        this.A04 = null;
        C39321nI c39321nI = this.A0R;
        char[] cArr2 = c39321nI.A05;
        if (cArr != cArr2 && cArr.length < cArr2.length) {
            throw AnonymousClass001.A0L("Trying to release buffer smaller than original");
        }
        c39321nI.A05 = null;
        c39321nI.A0D.A01(cArr, 0);
    }

    @Override // p000X.AbstractC90564Kn
    public void A2c() throws IOException {
        Reader reader = this.A05;
        if (reader != null) {
            if (this.A0R.A0E || A1a(EnumC38461lT.AUTO_CLOSE_SOURCE)) {
                reader.close();
            }
            this.A05 = null;
        }
    }

    public C39361nM(AbstractC91914Qt abstractC91914Qt, C39321nI c39321nI, C38581lf c38581lf, char[] cArr, int i, int i2) {
        super(c39321nI, i);
        ((AbstractC39331nJ) this).A00 = abstractC91914Qt;
        this.A05 = null;
        this.A04 = cArr;
        super.A05 = 0;
        super.A04 = i2;
        ((AbstractC90564Kn) this).A03 = 0;
        this.A0I = 0L;
        this.A08 = c38581lf;
        this.A07 = c38581lf.A0A;
        this.A06 = true;
    }
}
