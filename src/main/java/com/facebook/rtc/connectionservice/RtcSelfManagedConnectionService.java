package com.facebook.rtc.connectionservice;

import android.os.Bundle;
import android.telecom.Connection;
import android.telecom.ConnectionRequest;
import android.telecom.ConnectionService;
import android.telecom.DisconnectCause;
import android.telecom.PhoneAccountHandle;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC07770Ce;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C174218Bn;
import p000X.C19p;
import p000X.C24750yX;
import p000X.C78333kU;
import p000X.C8CK;
import p000X.C8SN;
import p000X.InterfaceC22123Ag7;

/* loaded from: classes5.dex */
public class RtcSelfManagedConnectionService extends ConnectionService {
    public C8CK A00;

    @Override // android.app.Service
    public void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, -675629722);
        int iA04 = C0DX.A04(498265768);
        super.onCreate();
        this.A00 = C8CK.A05.A01(this);
        C0DX.A0A(-186337422, iA04);
        AbstractC07770Ce.A02(-1087602652, iA00);
    }

    @Override // android.telecom.ConnectionService
    public Connection onCreateIncomingConnection(PhoneAccountHandle phoneAccountHandle, ConnectionRequest connectionRequest) {
        C24750yX.A0G(connectionRequest, 1);
        C78333kU c78333kU = C78333kU.A00;
        c78333kU.A04("RtcSelfManagedConnectionService", "onCreateIncomingConnection", null);
        C8CK c8ck = this.A00;
        if (c8ck == null) {
            C24750yX.A0O("rtcSelfManagedConnectionManager");
            throw C0RU.createAndThrow();
        }
        C8SN c8snA03 = c8ck.A03(connectionRequest, false);
        if (c8snA03 != null) {
            c78333kU.A04("RtcSelfManagedConnectionService", "Incoming connection created", null);
            return c8snA03;
        }
        Connection connectionCreateFailedConnection = Connection.createFailedConnection(new DisconnectCause(1));
        C24750yX.A0F(connectionCreateFailedConnection);
        return connectionCreateFailedConnection;
    }

    @Override // android.telecom.ConnectionService
    public void onCreateIncomingConnectionFailed(PhoneAccountHandle phoneAccountHandle, ConnectionRequest connectionRequest) {
        String string;
        C24750yX.A0G(connectionRequest, 1);
        C78333kU c78333kU = C78333kU.A00;
        c78333kU.A04("RtcSelfManagedConnectionService", "onCreateIncomingConnectionFailed", null);
        C8CK c8ck = this.A00;
        if (c8ck == null) {
            C24750yX.A0O("rtcSelfManagedConnectionManager");
            throw C0RU.createAndThrow();
        }
        Bundle extras = connectionRequest.getExtras();
        if (extras == null || (string = extras.getString("call_id")) == null) {
            return;
        }
        for (C174218Bn c174218Bn : c8ck.A02) {
            if (string.equals(c174218Bn.A07)) {
                c78333kU.A06("ConnectionServiceCoordinatorImpl", AbstractC10760Rg.A0Z("onCreateIncomingConnectionFailed: callback.onCallNotPermitted() for callId: ", string), null);
                InterfaceC22123Ag7 interfaceC22123Ag7 = c174218Bn.A04;
                if (interfaceC22123Ag7 != null) {
                    interfaceC22123Ag7.Bsd();
                }
                c174218Bn.A04 = null;
                c174218Bn.A07 = null;
                Object objRemove = c174218Bn.A0D.remove(string);
                if (objRemove == null) {
                    throw AnonymousClass001.A0P("onCreateIncomingConnectionFailed for untracked call");
                }
                FbUserSession fbUserSession = C19p.A07;
                AbstractC93754aD.A1E(c174218Bn.A0B);
                C174218Bn.A02((String) objRemove, true, false);
            }
        }
    }

    @Override // android.telecom.ConnectionService
    public Connection onCreateOutgoingConnection(PhoneAccountHandle phoneAccountHandle, ConnectionRequest connectionRequest) {
        C24750yX.A0G(connectionRequest, 1);
        C78333kU c78333kU = C78333kU.A00;
        c78333kU.A04("RtcSelfManagedConnectionService", "onCreateOutgoingConnection", null);
        C8CK c8ck = this.A00;
        if (c8ck == null) {
            C24750yX.A0O("rtcSelfManagedConnectionManager");
            throw C0RU.createAndThrow();
        }
        C8SN c8snA03 = c8ck.A03(connectionRequest, true);
        if (c8snA03 != null) {
            c78333kU.A04("RtcSelfManagedConnectionService", "Outgoing connection created", null);
            return c8snA03;
        }
        Connection connectionCreateFailedConnection = Connection.createFailedConnection(new DisconnectCause(1));
        C24750yX.A0F(connectionCreateFailedConnection);
        return connectionCreateFailedConnection;
    }

    @Override // android.telecom.ConnectionService
    public void onCreateOutgoingConnectionFailed(PhoneAccountHandle phoneAccountHandle, ConnectionRequest connectionRequest) {
        String string;
        C24750yX.A0G(connectionRequest, 1);
        C78333kU c78333kU = C78333kU.A00;
        c78333kU.A04("RtcSelfManagedConnectionService", "onCreateOutgoingConnectionFailed", null);
        C8CK c8ck = this.A00;
        if (c8ck == null) {
            C24750yX.A0O("rtcSelfManagedConnectionManager");
            throw C0RU.createAndThrow();
        }
        Bundle extras = connectionRequest.getExtras();
        if (extras == null || (string = extras.getString("call_id")) == null) {
            return;
        }
        for (C174218Bn c174218Bn : c8ck.A02) {
            if (string.equals(c174218Bn.A07)) {
                c78333kU.A06("ConnectionServiceCoordinatorImpl", AbstractC10760Rg.A0Z("onCreateOutgoingConnectionFailed: callback.onCallNotPermitted() for callId: ", string), null);
                InterfaceC22123Ag7 interfaceC22123Ag7 = c174218Bn.A05;
                if (interfaceC22123Ag7 != null) {
                    interfaceC22123Ag7.Bsd();
                }
                c174218Bn.A05 = null;
                c174218Bn.A07 = null;
                Object objRemove = c174218Bn.A0D.remove(string);
                if (objRemove == null) {
                    throw AnonymousClass001.A0P("onCreateOutgoingConnectionFailed for untracked call");
                }
                FbUserSession fbUserSession = C19p.A07;
                AbstractC93754aD.A1E(c174218Bn.A0B);
                C174218Bn.A02((String) objRemove, false, false);
            }
        }
    }
}
