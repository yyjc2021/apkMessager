package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.ser.std.CalendarSerializer;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import javax.xml.datatype.Duration;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.namespace.QName;
import p000X.AbstractC111145Jc;
import p000X.AbstractC38111ku;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C4UL;
import p000X.EnumC39391nP;
import p000X.InterfaceC55745Rnp;
import p000X.InterfaceC56093Rvi;
import p000X.RDI;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class CoreXMLSerializers extends RDI {

    public class XMLGregorianCalendarSerializer extends StdSerializer implements InterfaceC55745Rnp {
        public static final XMLGregorianCalendarSerializer A00 = new XMLGregorianCalendarSerializer();
        public JsonSerializer _delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XMLGregorianCalendarSerializer() {
            super(XMLGregorianCalendar.class);
            CalendarSerializer calendarSerializer = CalendarSerializer.A00;
            this._delegate = calendarSerializer;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }

        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) {
            XMLGregorianCalendar xMLGregorianCalendar = (XMLGregorianCalendar) obj;
            C4UL c4ulA03 = abstractC111145Jc.A03(EnumC39391nP.A0C, xMLGregorianCalendar);
            c4ulA03.A01 = XMLGregorianCalendar.class;
            C4UL c4ulA01 = abstractC111145Jc.A01(c4mk, c4ulA03);
            this._delegate.A0D(c4mk, abstractC90784Lo, xMLGregorianCalendar == null ? null : xMLGregorianCalendar.toGregorianCalendar());
            abstractC111145Jc.A02(c4mk, c4ulA01);
        }

        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            XMLGregorianCalendar xMLGregorianCalendar = (XMLGregorianCalendar) obj;
            this._delegate.A0D(c4mk, abstractC90784Lo, xMLGregorianCalendar == null ? null : xMLGregorianCalendar.toGregorianCalendar());
        }

        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
            XMLGregorianCalendar xMLGregorianCalendar = (XMLGregorianCalendar) obj;
            return this._delegate.A0G(abstractC90784Lo, xMLGregorianCalendar == null ? null : xMLGregorianCalendar.toGregorianCalendar());
        }

        @Override // p000X.InterfaceC55745Rnp
        public JsonSerializer AJt(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC90784Lo abstractC90784Lo) {
            JsonSerializer jsonSerializerA0J = abstractC90784Lo.A0J(interfaceC56093Rvi, this._delegate);
            if (jsonSerializerA0J == this._delegate) {
                return this;
            }
            XMLGregorianCalendarSerializer xMLGregorianCalendarSerializer = new XMLGregorianCalendarSerializer(XMLGregorianCalendar.class);
            xMLGregorianCalendarSerializer._delegate = jsonSerializerA0J;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return xMLGregorianCalendarSerializer;
        }
    }

    @Override // p000X.RDI, p000X.InterfaceC39141my
    public JsonSerializer AUZ(AbstractC38111ku abstractC38111ku) {
        Class cls = abstractC38111ku._class;
        if (Duration.class.isAssignableFrom(cls) || QName.class.isAssignableFrom(cls)) {
            return ToStringSerializer.A00;
        }
        if (XMLGregorianCalendar.class.isAssignableFrom(cls)) {
            return XMLGregorianCalendarSerializer.A00;
        }
        return null;
    }
}
