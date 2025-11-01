package p000X;

import java.util.List;

/* renamed from: X.8FU, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8FU {
    public C208939wQ A00;
    public C208129uN A01;
    public PeZ A02;
    public volatile InterfaceC22253AiZ A03;

    public static void A00(C8FU c8fu, PeZ peZ, C54057QnH c54057QnH) {
        String focusMode;
        if (c8fu.A03 != null) {
            InterfaceC22253AiZ interfaceC22253AiZ = c8fu.A03;
            if (peZ == null) {
                List listApD = interfaceC22253AiZ.ApD();
                peZ = null;
                if (!listApD.isEmpty()) {
                    int i = 0;
                    while (true) {
                        List list = AbstractC204419n0.A00;
                        if (i >= list.size()) {
                            break;
                        }
                        if (listApD.contains(list.get(i))) {
                            peZ = (PeZ) list.get(i);
                            break;
                        }
                        i++;
                    }
                }
            }
            String strA0c = AnonymousClass001.A0c(peZ, QDJ.A03);
            if (strA0c != null) {
                synchronized (c54057QnH) {
                    focusMode = c54057QnH.A00.getFocusMode();
                }
                if (!strA0c.equals(focusMode)) {
                    c54057QnH.A0A(strA0c);
                }
            } else {
                peZ = null;
            }
            c8fu.A02 = peZ;
        }
    }

    public synchronized void A01() {
        try {
            C175088Ff c175088Ff = C175088Ff.A0N;
            if (c175088Ff.A0J != null) {
                c175088Ff.A0J.setPreviewCallbackWithBuffer(null);
            }
        } finally {
        }
    }

    public boolean A02(C8FQ c8fq, C53568QOk c53568QOk) {
        C54057QnH c54057QnH;
        if (c53568QOk == null || !A03(c8fq.A02) || (c54057QnH = C175088Ff.A0N.A07) == null) {
            return false;
        }
        PeZ peZ = c53568QOk.A04;
        if (peZ != null || (peZ = this.A02) != null) {
            A00(this, peZ, c54057QnH);
        }
        PeY peY = c53568QOk.A03;
        if (peY != null) {
            AbstractC53608QSd.A00(peY, c54057QnH);
        }
        Float f = c53568QOk.A08;
        if (f != null) {
            AbstractC53608QSd.A01(c54057QnH, f.floatValue());
        }
        try {
            c54057QnH.A0D(false);
            return true;
        } catch (RuntimeException e) {
            StringBuffer stringBuffer = new StringBuffer("applyCaptureSettings failure ");
            stringBuffer.append(c53568QOk.toString());
            if (this.A02 != null) {
                stringBuffer.append(" lastSetFocusMode:");
                stringBuffer.append(this.A02);
            }
            C8FQ.A00(c8fq).BfI(new C51784P2p(e.getMessage() != null ? e.getMessage() : "applyCaptureSettings failure", e), "camera_error", "FbOpticDeviceController", "high", stringBuffer.toString(), null, AbstractC165607oQ.A06(this));
            return false;
        }
    }

    public boolean A03(EnumC174368Cd enumC174368Cd) {
        if (this.A03 == null) {
            return false;
        }
        C175088Ff c175088Ff = C175088Ff.A0N;
        if (c175088Ff.A0J != null) {
            return c175088Ff.A05 == (enumC174368Cd == EnumC174368Cd.FRONT ? C8L2.FRONT : C8L2.BACK);
        }
        return false;
    }
}
