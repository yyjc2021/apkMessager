package p000X;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.TnP, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59385TnP implements InterfaceC60118U8v {
    public AbstractC57055Sd1 A00;
    public C4LU A01;
    public C4LU A02;

    @Override // p000X.InterfaceC60118U8v
    public final void DNa(C58387TCn c58387TCn) throws UnsupportedEncodingException {
        C4LU c4lu;
        byte[] byteArray;
        C59523Trf c59523Trf;
        Class<?> cls;
        InterfaceC60119U8w interfaceC60119U8w;
        SU6 su6;
        SR3 sr3;
        AbstractC57055Sd1 abstractC57055Sd1 = this.A00;
        if (((SS8) abstractC57055Sd1).A00 == 0) {
            c4lu = this.A01;
            if (c4lu == null) {
                return;
            }
        } else {
            c4lu = this.A02;
        }
        U8j u8j = (U8j) c4lu.get();
        int i = ((SS8) abstractC57055Sd1).A00;
        int i2 = c58387TCn.A01;
        C58408TDn c58408TDn = c58387TCn.A00;
        Boolean boolValueOf = Boolean.valueOf(1 == (i ^ 1));
        TF7 tf7 = c58387TCn.A02;
        C57216Sj0 c57216Sj0 = new C57216Sj0();
        c57216Sj0.A06 = c58408TDn.A04;
        c57216Sj0.A07 = c58408TDn.A05;
        c57216Sj0.A08 = c58408TDn.A06;
        c57216Sj0.A09 = c58408TDn.A07;
        c57216Sj0.A00 = c58408TDn.A00;
        c57216Sj0.A0A = c58408TDn.A08;
        c57216Sj0.A01 = false;
        c57216Sj0.A02 = c58408TDn.A01;
        c57216Sj0.A03 = boolValueOf;
        c57216Sj0.A04 = c58408TDn.A02;
        c57216Sj0.A05 = c58408TDn.A03;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        tf7.A04 = c57216Sj0;
        try {
            TKC.A00();
            if (i == 0) {
                C57175Shx c57175ShxA00 = tf7.A00();
                O5Z o5z = new O5Z();
                C59531Trn.A00.AHV(o5z);
                o5z.A01 = true;
                C48298Myq c48298Myq = new C48298Myq(o5z);
                StringWriter stringWriter = new StringWriter();
                try {
                    c48298Myq.A00(stringWriter, c57175ShxA00);
                } catch (IOException unused) {
                }
                byteArray = stringWriter.toString().getBytes("utf-8");
            } else {
                C57175Shx c57175ShxA002 = tf7.A00();
                C59533Trp c59533Trp = new C59533Trp();
                C59531Trn.A00.AHV(c59533Trp);
                HashMap mapA12 = AbstractC50863Ofy.A12(c59533Trp.A01);
                HashMap mapA122 = AbstractC50863Ofy.A12(c59533Trp.A02);
                InterfaceC60205UDk interfaceC60205UDk = c59533Trp.A00;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    c59523Trf = new C59523Trf();
                    C59526Tri c59526Tri = new C59526Tri();
                    c59526Tri.A02 = false;
                    c59526Tri.A03 = false;
                    c59526Tri.A00 = c59523Trf;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c59523Trf.A00 = c59526Tri;
                    c59523Trf.A02 = byteArrayOutputStream;
                    c59523Trf.A03 = mapA12;
                    c59523Trf.A04 = mapA122;
                    c59523Trf.A01 = interfaceC60205UDk;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    cls = c57175ShxA002.getClass();
                    interfaceC60119U8w = (InterfaceC60119U8w) mapA12.get(cls);
                } catch (IOException unused2) {
                }
                if (interfaceC60119U8w == null) {
                    String strValueOf = String.valueOf(cls);
                    String.valueOf(strValueOf);
                    throw new C59884TzG("No encoder for ".concat(String.valueOf(strValueOf)));
                }
                interfaceC60119U8w.AQp(c57175ShxA002, c59523Trf);
                byteArray = byteArrayOutputStream.toByteArray();
            }
            if (i2 != 0) {
                su6 = SU6.DEFAULT;
                sr3 = new SR3();
                if (byteArray == null) {
                    throw AnonymousClass001.A0R("Null payload");
                }
            } else {
                su6 = SU6.VERY_LOW;
                sr3 = new SR3();
                if (byteArray == null) {
                    throw AnonymousClass001.A0R("Null payload");
                }
            }
            sr3.A01 = byteArray;
            sr3.A00 = su6;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            u8j.Cup(sr3);
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
