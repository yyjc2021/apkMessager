package p000X;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.TnM, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59382TnM implements InterfaceC60116U8t {
    public AbstractC56954SbO A00;
    public C4LU A01;
    public C4LU A02;

    @Override // p000X.InterfaceC60116U8t
    public final void DNZ(C57132Sfq c57132Sfq) throws UnsupportedEncodingException {
        C4LU c4lu;
        byte[] byteArray;
        C59522Tre c59522Tre;
        Class<?> cls;
        InterfaceC60119U8w interfaceC60119U8w;
        AbstractC56954SbO abstractC56954SbO = this.A00;
        if (((C56695SRy) abstractC56954SbO).A00 == 0) {
            c4lu = this.A01;
            if (c4lu == null) {
                return;
            }
        } else {
            c4lu = this.A02;
        }
        U8j u8j = (U8j) c4lu.get();
        int i = ((C56695SRy) abstractC56954SbO).A00;
        C58407TDm c58407TDm = c57132Sfq.A01;
        Boolean boolValueOf = Boolean.valueOf(1 == (i ^ 1));
        C58425TEt c58425TEt = c57132Sfq.A00;
        C57215Siz c57215Siz = new C57215Siz();
        c57215Siz.A06 = c58407TDm.A04;
        c57215Siz.A07 = c58407TDm.A05;
        c57215Siz.A08 = c58407TDm.A06;
        c57215Siz.A09 = c58407TDm.A07;
        c57215Siz.A00 = c58407TDm.A00;
        c57215Siz.A0A = c58407TDm.A08;
        c57215Siz.A01 = false;
        c57215Siz.A02 = c58407TDm.A01;
        c57215Siz.A03 = boolValueOf;
        c57215Siz.A04 = c58407TDm.A02;
        c57215Siz.A05 = c58407TDm.A03;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c58425TEt.A02 = c57215Siz;
        try {
            TKB.A00();
            if (i == 0) {
                C57152Sh5 c57152Sh5A00 = c58425TEt.A00();
                O5Z o5z = new O5Z();
                C59530Trm.A00.AHV(o5z);
                o5z.A01 = true;
                C48298Myq c48298Myq = new C48298Myq(o5z);
                StringWriter stringWriter = new StringWriter();
                try {
                    c48298Myq.A00(stringWriter, c57152Sh5A00);
                } catch (IOException unused) {
                }
                byteArray = stringWriter.toString().getBytes("utf-8");
            } else {
                C57152Sh5 c57152Sh5A002 = c58425TEt.A00();
                C59532Tro c59532Tro = new C59532Tro();
                C59530Trm.A00.AHV(c59532Tro);
                HashMap mapA12 = AbstractC50863Ofy.A12(c59532Tro.A01);
                HashMap mapA122 = AbstractC50863Ofy.A12(c59532Tro.A02);
                InterfaceC60205UDk interfaceC60205UDk = c59532Tro.A00;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    c59522Tre = new C59522Tre();
                    C59525Trh c59525Trh = new C59525Trh();
                    c59525Trh.A02 = false;
                    c59525Trh.A03 = false;
                    c59525Trh.A00 = c59522Tre;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c59522Tre.A00 = c59525Trh;
                    c59522Tre.A02 = byteArrayOutputStream;
                    c59522Tre.A03 = mapA12;
                    c59522Tre.A04 = mapA122;
                    c59522Tre.A01 = interfaceC60205UDk;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    cls = c57152Sh5A002.getClass();
                    interfaceC60119U8w = (InterfaceC60119U8w) mapA12.get(cls);
                } catch (IOException unused2) {
                }
                if (interfaceC60119U8w == null) {
                    String strValueOf = String.valueOf(cls);
                    String.valueOf(strValueOf);
                    throw new C59884TzG("No encoder for ".concat(String.valueOf(strValueOf)));
                }
                interfaceC60119U8w.AQp(c57152Sh5A002, c59522Tre);
                byteArray = byteArrayOutputStream.toByteArray();
            }
            SU6 su6 = SU6.VERY_LOW;
            SR3 sr3 = new SR3();
            if (byteArray == null) {
                throw AnonymousClass001.A0R("Null payload");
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
